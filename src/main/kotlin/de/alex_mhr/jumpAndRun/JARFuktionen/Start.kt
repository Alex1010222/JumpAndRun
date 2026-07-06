package de.alex_mhr.jumpAndRun.JARFuktionen

import org.bukkit.GameMode
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import java.util.UUID

val playerLocation : MutableMap<UUID, Location> = mutableMapOf()
class Start {
    fun Startfunktion(player: Player) {
        val Druckplatte = ItemStack(Material.HEAVY_WEIGHTED_PRESSURE_PLATE)
        val metaD = Druckplatte.getItemMeta()
        metaD.setDisplayName("Zurück")
        Druckplatte.setItemMeta(metaD)

        val Bett = ItemStack(Material.RED_BED)
        val metaB = Bett.getItemMeta()
        metaB.setDisplayName("Aufgeben")
        Bett.setItemMeta(metaB)

        player.inventory.setItem(3, Druckplatte)
        player.inventory.setItem(5, Bett)

        val loc = player.getLocation()
        playerLocation[player.uniqueId] = loc

        player.gameMode = GameMode.ADVENTURE
    }
}