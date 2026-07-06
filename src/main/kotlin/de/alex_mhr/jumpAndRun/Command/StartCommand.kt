package de.alex_mhr.jumpAndRun.Command

import de.alex_mhr.jumpAndRun.JARFuktionen.Start
import dev.jorel.commandapi.kotlindsl.commandTree
import dev.jorel.commandapi.kotlindsl.playerExecutor
import org.bukkit.Material
import org.bukkit.inventory.ItemStack


fun StartCommand() = commandTree("Start") {
    playerExecutor { player, arguments ->
        Start().Startfunktion(player)
    }
}