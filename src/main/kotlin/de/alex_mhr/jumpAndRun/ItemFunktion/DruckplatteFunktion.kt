package de.alex_mhr.jumpAndRun.ItemFunktion

import de.alex_mhr.jumpAndRun.Actionbar.Bar
import de.alex_mhr.jumpAndRun.JARFuktionen.CheckpointLoc
import de.alex_mhr.jumpAndRun.JARFuktionen.Startlocation
import de.alex_mhr.jumpAndRun.JARFuktionen.playerLocation
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import java.util.UUID

public val Respawn = HashMap<UUID, Int>()
class DruckplatteFunktion: Listener {
    @EventHandler
    fun onInteract(event: PlayerInteractEvent) {
        val action = event.action
        val player = event.player
        val startloc = Startlocation[player.uniqueId] ?: return
        val locC = CheckpointLoc[player.uniqueId]



        if (player.inventory.itemInMainHand.type == Material.HEAVY_WEIGHTED_PRESSURE_PLATE) {
            if (action == Action.RIGHT_CLICK_BLOCK ||
                action == Action.RIGHT_CLICK_AIR ||
                action == Action.LEFT_CLICK_BLOCK ||
                action == Action.LEFT_CLICK_AIR
            ) {
                Respawn[player.uniqueId] = (Respawn[player.uniqueId] ?: 0) + 1

                Bar(player)

                if (locC == null) {
                    player.teleportAsync(startloc)
                } else {
                    player.teleportAsync(locC)

                }
            }
        }
    }
}