package gg.mxr.client.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import gg.mxr.client.module.ClientModule;
import gg.mxr.client.module.ModuleCategory;
import gg.mxr.client.module.ModuleRegistry;
import gg.mxr.client.MXRClient;
import gg.mxr.client.performance.PerformanceProfile;
import gg.mxr.client.performance.PerformanceSettings;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Rounded four-column module browser, wired to the live registry. */
public final class ClickGuiScreen extends Screen {
    private static final int BACKDROP=0xA9000000, PANEL=0xFF141518, HEADER=0xFF17181C;
    private static final int SURFACE=0xFF1D1F24, HOVER=0xFF292C35, TEXT=0xFFE7E8EC;
    private static final int MUTED=0xFF858891, ACCENT=0xFF665BFF;
    private static final String[] TABS={"Modules","Config","Friends","HUD","Performance"};
    private static final Map<String, Float> ANIMATION = new HashMap<>();
    private static final Map<String, String> MODULE_ERRORS = new HashMap<>();
    private static long lastAnimationNanos = System.nanoTime();
    private String tab="Modules";
    private ModuleCategory category=ModuleCategory.COMBAT;
    private int scroll;
    private String search="";
    public ClickGuiScreen(){super(Component.translatable("screen.mxrclient.click_gui"));}

    @Override public void extractRenderState(GuiGraphicsExtractor g,int mouseX,int mouseY,float partialTick){
        g.fill(0,0,width,height,BACKDROP);
        int pw=Math.min(1160,width-36),ph=Math.min(680,height-36),x=(width-pw)/2,y=(height-ph)/2;
        RoundedDrawing.fill(g,x,y,pw,ph,20,PANEL);
        RoundedDrawing.fill(g,x,y,pw,52,20,HEADER); g.fill(x,y+35,x+pw,y+52,HEADER);
        g.text(font,"MXR",x+22,y+18,TEXT,false); g.text(font,"◆",x+64,y+18,ACCENT,false);
        g.text(font,"⌕",x+pw-42,y+18,MUTED,false);
        int nx=x+22,ny=y+62;
        for(String t:TABS){int tw=font.width(t);if(tab.equals(t))RoundedDrawing.fill(g,nx-8,ny-7,tw+20,28,8,SURFACE);
            g.text(font,t,nx,ny+2,tab.equals(t)?TEXT:MUTED,false);nx+=tw+34;}
        g.fill(x+16,y+99,x+pw-16,y+100,0xFF24262B);
        int body=y+116;
        if(tab.equals("Modules")){
            int cx=x+24;
            for(ModuleCategory c:ModuleCategory.values()){
                String label=c.displayName();int cw=font.width(label)+22;
                if(category==c)RoundedDrawing.fill(g,cx-8,body-5,cw,27,8,SURFACE);
                g.text(font,label,cx,body+3,category==c?TEXT:MUTED,false);cx+=cw+8;
            }
            renderModules(g,x+12,body+40,pw-24,mouseX,mouseY);
        }else if(tab.equals("Performance")) renderPerformance(g,x+22,body+18,pw-44,mouseX,mouseY);
        else{
            RoundedDrawing.fill(g,x+22,body+18,pw-44,100,13,SURFACE);
            g.text(font,tab+" workspace",x+42,body+40,TEXT,false);
            g.text(font,"This workspace is part of the MXR module framework.",x+42,body+62,MUTED,false);
        }
        super.extractRenderState(g,mouseX,mouseY,partialTick);
    }

    private void renderModules(GuiGraphicsExtractor g,int x,int top,int availableWidth,int mx,int my){
        List<ClientModule> modules=new ArrayList<>(ModuleRegistry.inCategory(category));
        int gap=12,columns=availableWidth>=850?4:availableWidth>=560?3:2;
        int cardW=(availableWidth-gap*(columns-1))/columns,cardH=116;
        int start=Math.min(scroll,Math.max(0,modules.size()-1));
        long now=System.nanoTime();
        float step=Math.min(1.0f,(now-lastAnimationNanos)/85_000_000.0f);
        lastAnimationNanos=now;
        for(int index=start;index<modules.size();index++){
            ClientModule m=modules.get(index);int visible=index-start;
            int col=visible%columns,row=visible/columns;
            int cx=x+col*(cardW+gap),cy=top+row*(cardH+gap);
            if(cy>height-35)continue;
            boolean active=m.isEnabled();
            boolean hovered=inside(mx,my,cx,cy,cardW,cardH);
            float target=active?1.0f:0.0f;
            float progress=ANIMATION.getOrDefault(m.id(),target);
            progress+=(target-progress)*step;
            ANIMATION.put(m.id(),progress);
            RoundedDrawing.fill(g,cx,cy,cardW,cardH,13,hovered?HOVER:SURFACE);
            g.text(font,"ⓘ",cx+14,cy+14,MUTED,false);
            RoundedDrawing.fill(g,cx+cardW-58,cy+12,40,22,11,lerpColor(0xFF292B31,ACCENT,progress));
            int knobX=cx+cardW-55+Math.round(progress*18);
            RoundedDrawing.fill(g,knobX,cy+15,16,16,8,0xFFF5F5F7);
            g.text(font,m.name(),cx+15,cy+cardH-38,TEXT,false);
            String error=MODULE_ERRORS.get(m.id());
            String desc=error==null?m.description():"Unavailable: "+error;
            if(desc.length()>Math.max(12,cardW/5))desc=desc.substring(0,Math.max(10,cardW/5-1))+"…";
            g.text(font,desc,cx+15,cy+cardH-22,error==null?MUTED:0xFFFF8B8B,false);
        }
        g.text(font,modules.size()+" modules  •  click a card to toggle",x+4,height-28,MUTED,false);
    }

    private void renderPerformance(GuiGraphicsExtractor g,int x,int y,int w,int mx,int my){
        g.text(font,"PERFORMANCE PROFILES",x+4,y,TEXT,false);
        g.text(font,"Reduce rendering and simulation workload with one click.",x+4,y+20,MUTED,false);
        PerformanceProfile[] profiles=PerformanceProfile.values();
        for(int i=0;i<profiles.length;i++){
            PerformanceProfile p=profiles[i];int cy=y+54+i*82;boolean selected=PerformanceSettings.active()==p;
            RoundedDrawing.fill(g,x,cy,w,72,12,selected?0xFF25243A:(inside(mx,my,x,cy,w,72)?HOVER:SURFACE));
            g.text(font,p.label(),x+18,cy+15,selected?0xFFB8AEFF:TEXT,false);
            g.text(font,"Render "+p.renderDistance()+" chunks • Simulation "+p.simulationDistance()
                +" • Entity range "+Math.round(p.entityDistance()*100)+"%",x+18,cy+38,MUTED,false);
            if(selected)g.text(font,"ACTIVE",x+w-64,cy+27,ACCENT,false);
        }
        int iy=y+54+profiles.length*82+12;
        RoundedDrawing.fill(g,x,iy,w,66,12,SURFACE);
        g.text(font,"Additional performance controls",x+18,iy+12,TEXT,false);
        g.text(font,"Clouds, shadows, VSync, mipmaps, particles and biome blending.",x+18,iy+34,MUTED,false);
    }

    private static int lerpColor(int from,int to,float amount){
        float t=Math.max(0.0f,Math.min(1.0f,amount));
        int a=(int)(((from>>>24)&255)+(((to>>>24)&255)-((from>>>24)&255))*t);
        int r=(int)(((from>>>16)&255)+(((to>>>16)&255)-((from>>>16)&255))*t);
        int green=(int)(((from>>>8)&255)+(((to>>>8)&255)-((from>>>8)&255))*t);
        int b=(int)((from&255)+((to&255)-(from&255))*t);
        return (a<<24)|(r<<16)|(green<<8)|b;
    }
    private static boolean inside(double mx,double my,int x,int y,int w,int h){return mx>=x&&mx<=x+w&&my>=y&&my<=y+h;}
    @Override public boolean mouseClicked(MouseButtonEvent event,boolean doubleClick){
        int button=event.buttonInfo().button();
        if(button!=0 && button!=1)return super.mouseClicked(event,doubleClick);
        double mx=event.x(),my=event.y();int pw=Math.min(1160,width-36),ph=Math.min(680,height-36);
        int x=(width-pw)/2,y=(height-ph)/2,nx=x+22,ny=y+62;
        for(String t:TABS){int tw=font.width(t);if(inside(mx,my,nx-8,ny-7,tw+20,28)){tab=t;scroll=0;return true;}nx+=tw+34;}
        int body=y+116;
        if(tab.equals("Modules")){
            int cx=x+16;
            for(ModuleCategory c:ModuleCategory.values()){String label=c.displayName();int cw=font.width(label)+38;
                if(inside(mx,my,cx,body-5,cw,27)){category=c;scroll=0;return true;}cx+=cw-8;}
            List<ClientModule> modules=new ArrayList<>(ModuleRegistry.inCategory(category));
            int available=pw-24,gap=12,columns=available>=850?4:available>=560?3:2;
            int cardW=(available-gap*(columns-1))/columns,cardH=116;
            int top=body+40;
            for(int i=scroll;i<modules.size();i++){int visible=i-scroll,col=visible%columns,row=visible/columns;
                int mx0=x+12+col*(cardW+gap),my0=top+row*(cardH+gap);
                if(inside(mx,my,mx0,my0,cardW,cardH)){
                    ClientModule module=modules.get(i);
                    try {
                        module.toggle();
                        MODULE_ERRORS.remove(module.id());
                    } catch (RuntimeException exception) {
                        String message=exception.getMessage()==null?"Activation failed":exception.getMessage();
                        MODULE_ERRORS.put(module.id(),message);
                        MXRClient.LOGGER.warn("Could not toggle MXR module {}.",module.id(),exception);
                    }
                    return true;
                }}
        }
        if(tab.equals("Performance")){
            int py=y+116+18+54;
            for(PerformanceProfile p:PerformanceProfile.values()){if(inside(mx,my,x+22,py,pw-44,72)){PerformanceSettings.select(p);return true;}py+=82;}
        }
        return super.mouseClicked(event,doubleClick);
    }
    @Override public boolean mouseScrolled(double mouseX,double mouseY,double scrollX,double scrollY){
        if(tab.equals("Modules"))scroll=Math.max(0,scroll-(int)Math.signum(scrollY)*4);
        return true;
    }
    @Override public boolean isPauseScreen(){return false;}
}
