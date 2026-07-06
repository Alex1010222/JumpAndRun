package de.alex_mhr.jumpAndRun.JARFuktionen

import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.block.Action.PHYSICAL
import org.bukkit.event.player.PlayerInteractEvent
import java.util.UUID


val Startlocation: MutableMap<UUID, Location> = mutableMapOf()
class StartDruckplatte: Listener {
    @EventHandler
    fun onInteract(event: PlayerInteractEvent) {
        val player = event.player
        val action = event.action
        val block = event.clickedBlock

        if (action == Action.PHYSICAL) {
            if (block?.type == Material.HEAVY_WEIGHTED_PRESSURE_PLATE) {
                val loc = player.getLocation()
                Startlocation[player.uniqueId] = loc
                player.sendMessage("Leglos")
            }
        }
    }
}