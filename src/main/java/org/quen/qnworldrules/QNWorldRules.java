package org.quen.qnworldrules;

import org.quen.qnworldrules.command.WorldRulesCommand;
import org.quen.qnworldrules.config.Lang;
import org.quen.qnworldrules.config.Law;
import org.quen.qnworldrules.listener.*;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.*;
import java.util.logging.Level;

public class QNWorldRules extends JavaPlugin {
    private static QNWorldRules plugin;

    public static QNWorldRules getPlugin() {
        return plugin;
    }

    public QNWorldRules() {
        plugin = this;
    }

    @Override
    public void onEnable() {
        Lang.load();
        Law.load();
        WorldRulesCommand.init();
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new LawListener(), this);
        pm.registerEvents(new BedExplodeListener(), this);
        if (hasClass("org.bukkit.event.entity.EntitySpawnEvent")) {
            pm.registerEvents(new SpawnListener(), this);
        }
        if (hasClass("org.bukkit.event.entity.EntityPickupItemEvent")) {
            pm.registerEvents(new PickupItemListener(), this);
        }
        if (hasClass("org.bukkit.event.entity.EntityTransformEvent")) {
            pm.registerEvents(new TransformListener(), this);
        } else {
            pm.registerEvents(new TransformListenerLegacy(), this);
        }
        if (hasClass("org.bukkit.block.data.Waterlogged")) {
            pm.registerEvents(new LiquidFlowListener(), this);
        } else {
            pm.registerEvents(new LiquidFlowListenerLegacy(), this);
        }
        if (hasClass("org.bukkit.event.weather.LightningStrikeEvent$Cause")) {
            pm.registerEvents(new LightningStrikeListener(), this);
        } else {
            pm.registerEvents(new LightningStrikeListenerLegacy(), this);
        }
        if (hasEnum(Material.class, "TURTLE_EGG")) {
            pm.registerEvents(new TurtleEggListener(), this);
        }
        if (hasEnum(Material.class, "RESPAWN_ANCHOR")) {
            pm.registerEvents(new RespawnAnchorExplodeListener(), this);
        }
    }

    @Override
    public void saveResource(String resourcePath, boolean replace) {
        if (resourcePath == null || resourcePath.equals("")) {
            throw new IllegalArgumentException("ResourcePath cannot be null or empty");
        }

        resourcePath = resourcePath.replace('\\', '/');
        InputStream in = getResource(resourcePath);
        if (in == null) {
            throw new IllegalArgumentException("The embedded resource '" + resourcePath + "' cannot be found in " + getFile());
        }

        File outFile = new File(getDataFolder(), resourcePath);
        int lastIndex = resourcePath.lastIndexOf('/');
        File outDir = new File(getDataFolder(), resourcePath.substring(0, lastIndex >= 0 ? lastIndex : 0));

        if (!outDir.exists()) {
            outDir.mkdirs();
        }

        try {
            if (!outFile.exists() || replace) {
                OutputStream out = new FileOutputStream(outFile);
                byte[] buf = new byte[1024];
                int len;
                while ((len = in.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
                out.close();
                in.close();
            }
        } catch (IOException ex) {
            getLogger().log(Level.SEVERE, "Could not save " + outFile.getName() + " to " + outFile, ex);
        }
    }

    private static boolean hasClass(String className) {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    private static <E extends Enum<E>> boolean hasEnum(Class<E> enumType, String enumName) {
        try {
            Enum.valueOf(enumType, enumName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
