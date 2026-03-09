package org.quen.qnworldrules.listener;

import org.quen.qnworldrules.config.Law;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;

public class SpawnListener implements Listener {
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEntitySpawn(EntitySpawnEvent e) {
        Entity entity = e.getEntity();
        if (Law.get(entity.getWorld()).preventEntitySpawn.test(entity.getType())) {
            e.setCancelled(true);
        }
    }
}
