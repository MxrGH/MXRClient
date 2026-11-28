package gg.mxr.client.module;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Central registry; registration order is preserved for a stable ClickGUI. */
public final class ModuleRegistry {
    private static final Map<String, ClientModule> MODULES = new LinkedHashMap<>();
    private ModuleRegistry() {}

    public static synchronized <T extends ClientModule> T register(T module) {
        if (MODULES.putIfAbsent(module.id(), module) != null) {
            throw new IllegalStateException("Duplicate module id: " + module.id());
        }
        return module;
    }

    public static synchronized Optional<ClientModule> find(String id) {
        return Optional.ofNullable(MODULES.get(id));
    }

    public static synchronized Collection<ClientModule> all() {
        return Collections.unmodifiableList(MODULES.values().stream().toList());
    }

    public static synchronized Collection<ClientModule> inCategory(ModuleCategory category) {
        return MODULES.values().stream().filter(module -> module.category() == category).toList();
    }
}
