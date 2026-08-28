package com.donutorders.command;

import com.donutorders.manager.GUIManager;
import com.donutorders.util.MessageHelper;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;

/**
 * Handles {@code /orders} — opens the public order marketplace.
 */
public class OrdersCommand implements CommandExecutor, TabCompleter {

    private final GUIManager guiManager;

    public OrdersCommand(GUIManager guiManager) {
        this.guiManager = guiManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command,
                             String label, String[] args) {
        if (!(sender instanceof Player player)) {
            MessageHelper.send(sender, "player-only",
                "&cᴏɴʟʏ ᴘʟᴀʏᴇʀꜱ ᴄᴀɴ ᴜꜱᴇ ᴛʜɪꜱ ᴄᴏᴍᴍᴀɴᴅ.");
            return true;
        }

        if (!player.hasPermission("donutorders.use")) {
            MessageHelper.send(player, "no-permission",
                "&cʏᴏᴜ ᴅᴏ ɴᴏᴛ ʜᴀᴠᴇ ᴘᴇʀᴍɪꜱꜱɪᴏɴ ᴛᴏ ᴅᴏ ᴛʜᴀᴛ.");
            return true;
        }

        if (args.length > 0) {
            MessageHelper.send(player, "command.orders.usage",
                "&cᴜꜱᴀɢᴇ: /orders");
            return true;
        }

        guiManager.openPublicOrders(player, 0);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command,
                                      String alias, String[] args) {
        return Collections.emptyList();
    }
}
