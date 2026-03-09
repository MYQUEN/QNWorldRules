package org.quen.qnworldrules.listener;

import org.quen.qnworldrules.config.Law;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.weather.LightningStrikeEvent;

public class LightningStrikeListenerLegacy implements Listener {
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onThunderChange(LightningStrikeEvent e) {
        if (Law.get(e.getWorld()).disableWeatherLightning) {
            e.setCancelled(true);
        }
    }
}
