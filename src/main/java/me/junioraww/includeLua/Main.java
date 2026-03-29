package me.junioraww.includeLua;

import org.bukkit.plugin.java.JavaPlugin;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.jse.JsePlatform;

public final class Main extends JavaPlugin {

  @Override
  public void onEnable() {
    try {
      Globals globals = JsePlatform.standardGlobals();
      LuaValue chunk = globals.load("print(\"IncludeLua: Hello, World!\")");
      chunk.call();
    } catch (Exception error) {
      getLogger().info("Error testing lua script!");
      error.printStackTrace();
      getServer().getPluginManager().disablePlugin(this);
    }
  }

  @Override
  public void onDisable() {
    // Plugin shutdown logic
  }
}
