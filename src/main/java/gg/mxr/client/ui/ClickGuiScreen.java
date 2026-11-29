package gg.mxr.client.ui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import gg.mxr.client.MXRClient;
import gg.mxr.client.module.ClientModule;
import gg.mxr.client.module.ModuleCategory;
import gg.mxr.client.module.ModuleRegistry;
import gg.mxr.client.performance.PerformanceProfile;
import gg.mxr.client.performance.PerformanceSettings;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Branded, rounded MXR client dashboard with readable category navigation. */
public final class ClickGuiScreen extends Screen {
    private static final int BACKDROP=0x26000000;
    private static final int PANEL=0xC811141B;
    private static final int HEADER=0xD0171C27;
    private static final int SURFACE=0xB8202735;
    private static final int SURFACE_HOVER=0xD02B374A;
    private static final int SURFACE_SELECTED=0xD026334A;
    private static final int TEXT=0xFFF3F6FC;
    private static final int MUTED=0xFFAAB5C6;
    private static final int SUBTLE=0xFF74839A;
    private static final int ACCENT=0xFF7C6CFF;
    private static final int CYAN=0xFF43D9D0;
    private static final String[] TABS={"Modules","Performance","About"};
    private static final Map<String,Float> ANIMATION=new HashMap<>();
    private static final Map<String,String> MODULE_ERRORS=new HashMap<>();
    private static long lastAnimationNanos=System.nanoTime();

    private String tab="Modules";
    private ModuleCategory category=ModuleCategory.COMBAT;
    private int moduleScrollRows;
    private int categoryScroll;
    private int performanceScroll;
    private int windowX,windowY,windowW,windowH;

    public ClickGuiScreen(){super(Component.translatable("screen.mxrclient.click_gui"));}

    private void updateBounds(){
        windowW=Math.min(1180,Math.max(320,width-20));
        windowH=Math.min(700,Math.max(320,height-20));
        windowX=(width-windowW)/2;
        windowY=(height-windowH)/2;
    }

    @Override public void extractRenderState(GuiGraphicsExtractor g,int mouseX,int mouseY,float partialTick){
        updateBounds();
        g.fill(0,0,width,height,BACKDROP);
        RoundedDrawing.fill(g,windowX+3,windowY+5,windowW,windowH,22,0x66000000);
        RoundedDrawing.fill(g,windowX,windowY,windowW,windowH,22,PANEL);

        // Branded header.
        RoundedDrawing.fill(g,windowX,windowY,windowW,72,22,HEADER);
        g.fill(windowX,windowY+48,windowX+windowW,windowY+72,HEADER);
        RoundedDrawing.fill(g,windowX+20,windowY+18,38,38,12,ACCENT);
        RoundedDrawing.fill(g,windowX+26,windowY+24,26,26,8,0xFF20243A);
        g.text(font,"M",windowX+34,windowY+33,TEXT,true);
        g.text(font,"MXR",windowX+70,windowY+18,TEXT,true);
        g.text(font,"CLIENT",windowX+70,windowY+35,CYAN,false);
        if(windowW>=560)g.text(font,"JAVA 26.3  •  NEOFORGE",windowX+128,windowY+27,SUBTLE,false);
        if(windowW>=560){
            RoundedDrawing.fill(g,windowX+windowW-136,windowY+23,112,26,13,0xFF202B3B);
            g.text(font,"BUILD 57",windowX+windowW-111,windowY+32,CYAN,true);
        }

        // Compact top-level navigation.
        int tabX=windowX+22,tabY=windowY+88;
        for(String item:TABS){
            int tw=font.width(item);
            boolean selected=tab.equals(item);
            int hitW=tw+30;
            if(selected)RoundedDrawing.fill(g,tabX-10,tabY-7,hitW,29,9,SURFACE_SELECTED);
            g.text(font,item,tabX,tabY+2,selected?TEXT:MUTED,selected);
            tabX+=hitW+8;
        }
        g.fill(windowX+18,windowY+123,windowX+windowW-18,windowY+124,0xFF293343);

        if(tab.equals("Modules"))renderModulesPage(g,mouseX,mouseY);
        else if(tab.equals("Performance"))renderPerformancePage(g,mouseX,mouseY);
        else renderAboutPage(g);

        // Footer is kept visually separate from the scrollable content.
        g.fill(windowX+18,windowY+windowH-45,windowX+windowW-18,windowY+windowH-44,0xFF293343);
        g.text(font,"MXR CLIENT",windowX+24,windowY+windowH-29,SUBTLE,true);
        g.text(font,"CLIENT-SIDE UTILITIES  •  LOCAL SETTINGS",windowX+120,windowY+windowH-29,SUBTLE,false);
        super.extractRenderState(g,mouseX,mouseY,partialTick);
    }

    private void renderModulesPage(GuiGraphicsExtractor g,int mx,int my){
        int left=windowX+28;
        int contentW=windowW-56;
        int titleY=windowY+140;
        g.text(font,"MODULE CATEGORIES",left,titleY,SUBTLE,true);

        // Browser-style horizontal category tabs. Wheel over this strip to browse
        // categories without squeezing the game view into a narrow sidebar.
        ModuleCategory[] categories=ModuleCategory.values();
        int stripY=titleY+22;
        int tabX=left;
        int right=windowX+windowW-28;
        int[] tabWidths=new int[categories.length];
        for(int i=0;i<categories.length;i++)tabWidths[i]=font.width(categories[i].displayName())+34;
        int totalWidth=0;
        for(int w:tabWidths)totalWidth+=w+7;
        int maxStart=0;
        int used=0;
        while(maxStart<categories.length-1 && used+tabWidths[maxStart]+7<contentW){
            used+=tabWidths[maxStart]+7;
            maxStart++;
        }
        categoryScroll=clamp(categoryScroll,0,Math.max(0,categories.length-1));
        int drawn=0;
        for(int i=categoryScroll;i<categories.length;i++){
            int tw=tabWidths[i];
            if(tabX+tw>right)break;
            ModuleCategory c=categories[i];
            boolean selected=category==c;
            boolean hovered=inside(mx,my,tabX,stripY,tw,31);
            if(selected)RoundedDrawing.fill(g,tabX,stripY,tw,31,11,SURFACE_SELECTED);
            else if(hovered)RoundedDrawing.fill(g,tabX,stripY,tw,31,11,SURFACE_HOVER);
            RoundedDrawing.fill(g,tabX+8,stripY+7,17,17,6,selected?ACCENT:0x9935445A);
            g.text(font,c.displayName().substring(0,1),tabX+14,stripY+12,TEXT,true);
            g.text(font,c.displayName(),tabX+30,stripY+11,selected?TEXT:MUTED,selected);
            String count=Integer.toString(ModuleRegistry.inCategory(c).size());
            g.text(font,count,tabX+tw-10-font.width(count),stripY+11,selected?CYAN:SUBTLE,false);
            tabX+=tw+7;
            drawn++;
        }
        if(categoryScroll>0)g.text(font,"‹",left-16,stripY+9,CYAN,true);
        if(tabX<right && categoryScroll+drawn<categories.length)g.text(font,"›",right-8,stripY+9,CYAN,true);

        List<ClientModule> modules=new ArrayList<>(ModuleRegistry.inCategory(category));
        int enabled=(int)modules.stream().filter(ClientModule::isEnabled).count();
        int contentX=left;
        int contentTop=stripY+43;
        g.text(font,category.displayName(),contentX,contentTop,TEXT,true);
        g.text(font,modules.size()+" modules  •  "+enabled+" enabled",contentX,contentTop+19,MUTED,false);

        int top=contentTop+43;
        int bottom=windowY+windowH-76;
        int gap=9,cardH=Math.min(104,Math.max(72,bottom-top));
        int columns=contentW>=700?2:1;
        int cardW=(contentW-gap*(columns-1))/columns;
        int visibleRows=Math.max(1,(bottom-top+gap)/(cardH+gap));
        int totalRows=(modules.size()+columns-1)/columns;
        moduleScrollRows=clamp(moduleScrollRows,0,Math.max(0,totalRows-visibleRows));
        long now=System.nanoTime();
        float step=Math.min(1.0f,(now-lastAnimationNanos)/90_000_000.0f);
        lastAnimationNanos=now;

        for(int row=moduleScrollRows;row<totalRows && row<moduleScrollRows+visibleRows;row++){
            int y=top+(row-moduleScrollRows)*(cardH+gap);
            for(int col=0;col<columns;col++){
                int index=row*columns+col;
                if(index>=modules.size())continue;
                ClientModule module=modules.get(index);
                int x=contentX+col*(cardW+gap);
                boolean hovered=inside(mx,my,x,y,cardW,cardH);
                RoundedDrawing.fill(g,x,y,cardW,cardH,14,hovered?SURFACE_HOVER:SURFACE);
                RoundedDrawing.fill(g,x+12,y+12,28,28,10,module.isEnabled()?0xFF39345F:0xCC303B4D);
                g.text(font,module.name().substring(0,1).toUpperCase(),x+22,y+22,module.isEnabled()?0xFFC7C0FF:CYAN,true);
                float target=module.isEnabled()?1.0f:0.0f;
                float progress=ANIMATION.getOrDefault(module.id(),target);
                progress+=(target-progress)*step;
                ANIMATION.put(module.id(),progress);
                int toggleX=x+cardW-54;
                RoundedDrawing.fill(g,toggleX,y+14,40,22,11,lerpColor(0xFF3A4658,ACCENT,progress));
                RoundedDrawing.fill(g,toggleX+3+Math.round(progress*18),y+17,16,16,8,0xFFF8FAFF);
                g.text(font,fit(module.name(),cardW-88),x+48,y+22,TEXT,true);
                String error=MODULE_ERRORS.get(module.id());
                String description=error==null?module.description():"Unavailable: "+error;
                g.text(font,fit(description,cardW-26),x+13,y+57,error==null?MUTED:0xFFFF9999,false);
                if(module.isEnabled()){
                    RoundedDrawing.fill(g,x+13,y+78,7,7,3,CYAN);
                    g.text(font,"ENABLED",x+25,y+85,0xFFB8F4EC,true);
                }else g.text(font,"DISABLED",x+13,y+85,SUBTLE,false);
            }
        }
        if(modules.isEmpty()){
            RoundedDrawing.fill(g,contentX,top,contentW,90,14,SURFACE);
            g.text(font,"No modules in this category yet",contentX+18,top+28,MUTED,false);
        }
        if(totalRows>visibleRows){
            int trackX=windowX+windowW-13,trackY=top,trackH=bottom-top;
            RoundedDrawing.fill(g,trackX,trackY,4,trackH,2,0xAA303A4A);
            int thumbH=Math.max(24,trackH*visibleRows/totalRows);
            int thumbY=trackY+(trackH-thumbH)*moduleScrollRows/Math.max(1,totalRows-visibleRows);
            RoundedDrawing.fill(g,trackX,thumbY,4,thumbH,2,CYAN);
        }
        g.text(font,"SCROLL TO BROWSE  •  SCROLL TABS TO CHANGE CATEGORY",contentX,bottom+14,SUBTLE,false);
    }

    private void renderPerformancePage(GuiGraphicsExtractor g,int mx,int my){
        int x=windowX+28,y=windowY+145,w=windowW-56;
        g.text(font,"PERFORMANCE",x,y,TEXT,true);
        g.text(font,"Choose a preset to reduce rendering and simulation workload.",x,y+20,MUTED,false);
        PerformanceProfile[] profiles=PerformanceProfile.values();
        int top=y+52,bottom=windowY+windowH-58,cardH=76,gap=10;
        int visible=Math.max(1,(bottom-top+gap)/(cardH+gap));
        performanceScroll=clamp(performanceScroll,0,Math.max(0,profiles.length-visible));
        for(int i=performanceScroll;i<profiles.length && i<performanceScroll+visible;i++){
            PerformanceProfile profile=profiles[i];
            int cy=top+(i-performanceScroll)*(cardH+gap);
            boolean selected=PerformanceSettings.active()==profile;
            boolean hovered=inside(mx,my,x,cy,w,cardH);
            RoundedDrawing.fill(g,x,cy,w,cardH,13,selected?SURFACE_SELECTED:(hovered?SURFACE_HOVER:SURFACE));
            RoundedDrawing.fill(g,x+14,cy+14,28,28,9,selected?ACCENT:0xFF35445A);
            g.text(font,selected?"✓":"P",x+23,cy+25,TEXT,true);
            g.text(font,profile.label(),x+54,cy+24,selected?TEXT:TEXT,true);
            g.text(font,"Render "+profile.renderDistance()+" chunks   •   Simulation "+profile.simulationDistance()
                +"   •   Entity range "+Math.round(profile.entityDistance()*100)+"%",x+54,cy+47,MUTED,false);
            if(selected)g.text(font,"ACTIVE",x+w-64,cy+24,CYAN,true);
        }
        if(profiles.length>visible){
            int trackX=windowX+windowW-13,trackY=top,trackH=bottom-top;
            RoundedDrawing.fill(g,trackX,trackY,4,trackH,2,0xFF303A4A);
            int thumbH=Math.max(24,trackH*visible/profiles.length);
            int thumbY=trackY+(trackH-thumbH)*performanceScroll/Math.max(1,profiles.length-visible);
            RoundedDrawing.fill(g,trackX,thumbY,4,thumbH,2,CYAN);
        }
    }

    private void renderAboutPage(GuiGraphicsExtractor g){
        int x=windowX+30,y=windowY+150,w=windowW-60;
        RoundedDrawing.fill(g,x,y,w,116,16,SURFACE);
        RoundedDrawing.fill(g,x+18,y+18,48,48,13,ACCENT);
        g.text(font,"M",x+36,y+37,TEXT,true);
        g.text(font,"MXR CLIENT",x+82,y+32,TEXT,true);
        g.text(font,"A rounded, lightweight client-side utility dashboard.",x+82,y+52,MUTED,false);
        g.text(font,"Minecraft Java 26.3  •  NeoForge 26.3.0.117  •  Java 25",x+82,y+72,CYAN,false);
        RoundedDrawing.fill(g,x,y+132,w,78,14,SURFACE);
        g.text(font,"PROJECT STATUS",x+18,y+153,SUBTLE,true);
        g.text(font,"Development build — in-game compatibility testing is still required.",x+18,y+179,TEXT,false);
    }

    private String fit(String value,int maxWidth){
        if(value==null)return "";
        if(font.width(value)<=maxWidth)return value;
        String text=value;
        while(!text.isEmpty() && font.width(text+"…")>maxWidth)text=text.substring(0,text.length()-1);
        return text.isEmpty()?"…":text+"…";
    }
    private static int clamp(int value,int min,int max){return Math.max(min,Math.min(max,value));}
    private static boolean inside(double mx,double my,int x,int y,int w,int h){return mx>=x&&mx<=x+w&&my>=y&&my<=y+h;}

    private static int lerpColor(int from,int to,float amount){
        float t=Math.max(0.0f,Math.min(1.0f,amount));
        int a=(int)(((from>>>24)&255)+(((to>>>24)&255)-((from>>>24)&255))*t);
        int r=(int)(((from>>>16)&255)+(((to>>>16)&255)-((from>>>16)&255))*t);
        int green=(int)(((from>>>8)&255)+(((to>>>8)&255)-((from>>>8)&255))*t);
        int b=(int)((from&255)+((to&255)-(from&255))*t);
        return (a<<24)|(r<<16)|(green<<8)|b;
    }

    @Override public boolean mouseClicked(MouseButtonEvent event,boolean doubleClick){
        int button=event.buttonInfo().button();
        if(button!=0 && button!=1)return super.mouseClicked(event,doubleClick);
        updateBounds();
        double mx=event.x(),my=event.y();
        int tabX=windowX+22,tabY=windowY+88;
        for(String item:TABS){
            int hitW=font.width(item)+30;
            if(inside(mx,my,tabX-10,tabY-7,hitW,29)){tab=item;return true;}
            tabX+=hitW+8;
        }
        if(tab.equals("Modules")){
            ModuleCategory[] categories=ModuleCategory.values();
            int left=windowX+28,right=windowX+windowW-28;
            int stripY=windowY+162,categoryTabX=left;
            for(int i=categoryScroll;i<categories.length;i++){
                int tw=font.width(categories[i].displayName())+34;
                if(categoryTabX+tw>right)break;
                if(inside(mx,my,categoryTabX,stripY,tw,31)){
                    category=categories[i];moduleScrollRows=0;return true;
                }
                categoryTabX+=tw+7;
            }
            int contentX=left,contentW=windowW-56;
            int top=windowY+248,bottom=windowY+windowH-76;
            int gap=9,cardH=Math.min(104,Math.max(72,bottom-top)),columns=contentW>=700?2:1;
            int cardW=(contentW-gap*(columns-1))/columns;
            int visibleRows=Math.max(1,(bottom-top+gap)/(cardH+gap));
            List<ClientModule> modules=new ArrayList<>(ModuleRegistry.inCategory(category));
            int totalRows=(modules.size()+columns-1)/columns;
            moduleScrollRows=clamp(moduleScrollRows,0,Math.max(0,totalRows-visibleRows));
            for(int row=moduleScrollRows;row<totalRows && row<moduleScrollRows+visibleRows;row++){
                int y=top+(row-moduleScrollRows)*(cardH+gap);
                for(int col=0;col<columns;col++){
                    int index=row*columns+col;
                    if(index>=modules.size())continue;
                    int x=contentX+col*(cardW+gap);
                    if(inside(mx,my,x,y,cardW,cardH)){
                        ClientModule module=modules.get(index);
                        try{module.toggle();MODULE_ERRORS.remove(module.id());}
                        catch(RuntimeException exception){
                            String message=exception.getMessage()==null?"Activation failed":exception.getMessage();
                            MODULE_ERRORS.put(module.id(),message);
                            MXRClient.LOGGER.warn("Could not toggle MXR module {}.",module.id(),exception);
                        }
                        return true;
                    }
                }
            }
        }else if(tab.equals("Performance")){
            int x=windowX+28,y=windowY+197,w=windowW-56,bottom=windowY+windowH-58;
            int top=y,cardH=76,gap=10;
            int visible=Math.max(1,(bottom-top+gap)/(cardH+gap));
            PerformanceProfile[] profiles=PerformanceProfile.values();
            performanceScroll=clamp(performanceScroll,0,Math.max(0,profiles.length-visible));
            for(int i=performanceScroll;i<profiles.length && i<performanceScroll+visible;i++){
                int cy=top+(i-performanceScroll)*(cardH+gap);
                if(inside(mx,my,x,cy,w,cardH)){PerformanceSettings.select(profiles[i]);return true;}
            }
        }
        return super.mouseClicked(event,doubleClick);
    }

    @Override public boolean mouseScrolled(double mouseX,double mouseY,double scrollX,double scrollY){
        updateBounds();
        if(tab.equals("Modules")){
            int left=windowX+28;
            int stripY=windowY+162;
            if(mouseY>=stripY-4 && mouseY<=stripY+36 && mouseX>=left && mouseX<=windowX+windowW-28){
                ModuleCategory[] categories=ModuleCategory.values();
                categoryScroll=clamp(categoryScroll-(int)Math.signum(scrollY),0,Math.max(0,categories.length-1));
                return true;
            }
            int contentX=left;
            if(mouseX>=contentX && mouseX<=windowX+windowW-12 && mouseY>=windowY+205 && mouseY<=windowY+windowH-76){
                List<ClientModule> modules=new ArrayList<>(ModuleRegistry.inCategory(category));
                int columns=(windowW-56)>=700?2:1;
                int rows=(modules.size()+columns-1)/columns;
                int top=windowY+248,bottom=windowY+windowH-76;
                int cardH=Math.min(104,Math.max(72,bottom-top));
                int visible=Math.max(1,(bottom-top+9)/(cardH+9));
                moduleScrollRows=clamp(moduleScrollRows-(int)Math.signum(scrollY),0,Math.max(0,rows-visible));
                return true;
            }
        }else if(tab.equals("Performance")){
            int top=windowY+197,bottom=windowY+windowH-58;
            if(mouseY>=top-8 && mouseY<=bottom){
                int visible=Math.max(1,(bottom-top+10)/86);
                performanceScroll=clamp(performanceScroll-(int)Math.signum(scrollY),0,Math.max(0,PerformanceProfile.values().length-visible));
                return true;
            }
        }
        return super.mouseScrolled(mouseX,mouseY,scrollX,scrollY);
    }

    @Override public boolean isPauseScreen(){return false;}
}
