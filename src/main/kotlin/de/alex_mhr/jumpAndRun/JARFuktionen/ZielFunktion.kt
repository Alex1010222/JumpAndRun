package de.alex_mhr.jumpAndRun.JARFuktionen

import de.alex_mhr.jumpAndRun.Actionbar.Timer
import de.alex_mhr.jumpAndRun.Actionbar.Timer.minutes
import de.alex_mhr.jumpAndRun.Actionbar.Timer.seconds
import de.alex_mhr.jumpAndRun.ItemFunktion.Respawn
import org.bukkit.Material
import org.bukkit.Sound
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
        val sec = seconds[player.uniqueId] ?: 0
        val min = minutes[player.uniqueId] ?: 0
        val secFormatted = sec.toString().padStart(2, '0')
        val time = "$min:$secFormatted"

        if (action == Action.PHYSICAL) {
            if (block?.type == Material.POLISHED_BLACKSTONE_PRESSURE_PLATE) {


                val finaltime = Timer.stopTimer(player)
                player.sendMessage("Deine Zeit ist $time")

                player.teleportAsync(loc)

                CheckpointLoc.remove(player.uniqueId)
                Startlocation.remove(player.uniqueId)

                activeCheckpoint.remove(player.uniqueId)
                Respawn.remove(player.uniqueId)

                player.playSound(player.location, Sound.ENTITY_PLAYER_LEVELUP, 1f, 1f)
                player.inventory.clear()

            }
        }
    }
}


