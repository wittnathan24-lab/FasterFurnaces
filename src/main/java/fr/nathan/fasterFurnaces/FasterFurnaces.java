package fr.nathan.fasterFurnaces;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.FurnaceStartSmeltEvent;

public final class FasterFurnaces extends JavaPlugin implements Listener {

    private double cooktimeDivisor;

    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(this, this);
        // Charge la config et la valeur du diviseur
        saveDefaultConfig();
        this.cooktimeDivisor = getConfig().getDouble("cooktime_divisor", 4.0);
        if (this.cooktimeDivisor <= 0) {
            getLogger().warning("cooktime_divisor doit être > 0. Valeur invalide: " + this.cooktimeDivisor + ". Utilisation de 1.0.");
            this.cooktimeDivisor = 1.0;
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    @EventHandler
    public void onFurnaceStart(FurnaceStartSmeltEvent event) {
        // Récupère le temps total de cuisson prévu par défaut (en ticks)
        int defaultCookTime = event.getTotalCookTime();

        // Réduit selon le diviseur configuré (au minimum 1 tick)
        int fasterCookTime = Math.max(1, (int) Math.round(defaultCookTime / this.cooktimeDivisor));

        event.setTotalCookTime(fasterCookTime);
    }
}
