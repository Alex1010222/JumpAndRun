package de.alex_mhr.jumpAndRun.JARFuktionen

import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import java.util.UUID

val CheckpointLoc: MutableMap<UUID, Location> = mutableMapOf()
val activeCheckpoint: MutableMap<UUID, MutableSet<Location>> = mutableMapOf()


class CheckpointFunktion: Listener {

    @EventHandler
    fun onInteract(event: PlayerInteractEvent) {
        val player = event.player
        val action = event.action
        val block = event.clickedBlock


        if (action == Action.PHYSICAL) {
            if (block?.type == Material.LIGHT_WEIGHTED_PRESSURE_PLATE) {

                val platelocation = block.location

                val set = activeCheckpoint.getOrPut(player.uniqueId) { mutableSetOf() }

                if (!set.contains(platelocation)) {
                    set.add(platelocation)

                    val loc = player.getLocation()
                    CheckpointLoc[player.uniqueId] = loc

                    player.sendTitle("§eCheckpoint", "", 10,50,10)
                    player.playSound(player.location, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f)
                }
            }
        }
    }
}