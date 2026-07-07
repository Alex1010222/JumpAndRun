package de.alex_mhr.jumpAndRun

import de.alex_mhr.jumpAndRun.ItemFunktion.BettFunktion
import de.alex_mhr.jumpAndRun.ItemFunktion.DruckplatteFunktion
import de.alex_mhr.jumpAndRun.JARFuktionen.CheckpointFunktion
import de.alex_mhr.jumpAndRun.JARFuktionen.StartDruckplatte
import de.alex_mhr.jumpAndRun.JARFuktionen.ZielFunktion
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class ListenerManager(private val plugin: JavaPlugin) {
    fun register() {
        Bukkit.getPluginManager().registerEvents(BettFunktion(), plugin)
        Bukkit.getPluginManager().registerEvents(StartDruckplatte(plugin), plugin)
        Bukkit.getPluginManager().registerEvents(DruckplatteFunktion(), plugin)
        Bukkit.getPluginManager().registerEvents(CheckpointFunktion(), plugin)
        Bukkit.getPluginManager().registerEvents(ZielFunktion(), plugin)
    }
}