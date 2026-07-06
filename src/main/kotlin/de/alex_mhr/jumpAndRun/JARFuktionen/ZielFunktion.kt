package de.alex_mhr.jumpAndRun.JARFuktionen

import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent

class ZielFunktion: Listener {
    @EventHandler
    fun onInteract(event: PlayerInteractEvent) {
        val player = event.player
        val action = event.action
        val block = event.clickedBlock
        val loc = playerLocation[player.uniqueId] ?: return

        if (action == Action.PHYSICAL) {
            if (block?.type == Material.POLISHED_BLACKSTONE_PRESSURE_PLATE) {
                player.teleportAsync(loc)
                CheckpointLoc.clear()
                Startlocation.clear()
            }
        }
    }
}