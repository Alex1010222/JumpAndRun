package de.alex_mhr.jumpAndRun.ItemFunktion

import de.alex_mhr.jumpAndRun.Actionbar.Timer
import de.alex_mhr.jumpAndRun.JARFuktionen.CheckpointLoc
import de.alex_mhr.jumpAndRun.JARFuktionen.Startlocation
import de.alex_mhr.jumpAndRun.JARFuktionen.activeCheckpoint
import de.alex_mhr.jumpAndRun.JARFuktionen.playerLocation
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import java.util.UUID


class BettFunktion: Listener {
    @EventHandler
    fun onInteract(event: PlayerInteractEvent) {
        val action = event.action
        val player = event.player
        val loc = playerLocation[player.uniqueId] ?: return

        if (player.inventory.itemInMainHand.type == Material.RED_BED) {
            if (action == Action.RIGHT_CLICK_BLOCK ||
                action == Action.RIGHT_CLICK_AIR ||
                action == Action.LEFT_CLICK_BLOCK||
                action == Action.LEFT_CLICK_AIR
            ) {
                player.inventory.clear()
                player.teleportAsync(loc)
                CheckpointLoc.remove(player.uniqueId)
                Startlocation.remove(player.uniqueId)
                activeCheckpoint.remove(player.uniqueId)
                Respawn.remove(player.uniqueId)

                Timer.stopTimer(player)
            }
        }

    }
}