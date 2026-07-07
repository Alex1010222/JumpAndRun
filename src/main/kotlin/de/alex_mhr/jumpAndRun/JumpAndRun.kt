package de.alex_mhr.jumpAndRun

import org.bukkit.plugin.java.JavaPlugin

class JumpAndRun : JavaPlugin() {

    override fun onEnable() {
        // Plugin startup logic
        CommandManager().registerCommand(this)
        ListenerManager(this).register()
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
