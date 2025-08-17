package blocksky.cloud.blockRepair.commands;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

public class RepairCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("blockRepair.repair")) {
            sender.sendMessage("§cNie masz uprawnien do tej komendy!");
            return true;
        }

        Player target = null;
        String type = "hand";

        if (args.length == 0) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§cTa komenda moze byc wykonana tylko przez gracza!");
                return true;
            }
            target = (Player) sender;
        } else if (args.length == 1) {
            if (args[0].equalsIgnoreCase("all") || args[0].equalsIgnoreCase("hand")) {
                type = args[0].toLowerCase();
                if (!(sender instanceof Player)) {
                    sender.sendMessage("§cTa komenda moze byc wykonana tylko przez gracza!");
                    return true;
                }
                target = (Player) sender;
            } else {
                target = Bukkit.getPlayer(args[0]);
                if (target == null) {
                    sender.sendMessage("§cGracz nie jest online!");
                    return true;
                }
            }
        } else if (args.length == 2) {
            type = args[0].toLowerCase();
            if (!type.equals("all") && !type.equals("hand")) {
                sender.sendMessage("§cUzyj: /repair [hand/all] [gracz]");
                return true;
            }
            target = Bukkit.getPlayer(args[1]);
            if (target == null) {
                sender.sendMessage("§cGracz nie jest online!");
                return true;
            }
        } else {
            sender.sendMessage("§cUzyj: /repair [hand/all] [gracz]");
            return true;
        }

        if (type.equals("hand")) {
            repairHand(sender, target);
        } else {
            repairAll(sender, target);
        }

        return true;
    }

    private void repairHand(CommandSender sender, Player target) {
        ItemStack item = target.getInventory().getItemInMainHand();
        
        if (item == null || item.getType() == Material.AIR) {
            sender.sendMessage("§cGracz nie ma zadnego itemu w rece!");
            return;
        }

        if (repairItem(item)) {
            sender.sendMessage("§aNaprawiono item w rece gracza " + target.getName());
            if (!sender.equals(target)) {
                target.sendMessage("§aTwoj item w rece zostal naprawiony!");
            }
        } else {
            sender.sendMessage("§cItem nie wymaga naprawy!");
        }
    }

    private void repairAll(CommandSender sender, Player target) {
        boolean hasItems = false;
        boolean repairedAny = false;

        for (ItemStack item : target.getInventory().getContents()) {
            if (item != null && item.getType() != Material.AIR) {
                hasItems = true;
                if (repairItem(item)) {
                    repairedAny = true;
                }
            }
        }

        for (ItemStack item : target.getInventory().getArmorContents()) {
            if (item != null && item.getType() != Material.AIR) {
                hasItems = true;
                if (repairItem(item)) {
                    repairedAny = true;
                }
            }
        }

        ItemStack offHand = target.getInventory().getItemInOffHand();
        if (offHand != null && offHand.getType() != Material.AIR) {
            hasItems = true;
            if (repairItem(offHand)) {
                repairedAny = true;
            }
        }

        if (!hasItems) {
            sender.sendMessage("§cGracz nie ma zadnych itemow w ekwipunku!");
            return;
        }

        if (repairedAny) {
            sender.sendMessage("§aNaprawiono caly ekwipunek gracza " + target.getName());
            if (!sender.equals(target)) {
                target.sendMessage("§aTwoj caly ekwipunek zostal naprawiony!");
            }
        } else {
            sender.sendMessage("§cZadne itemy nie wymagaly naprawy!");
        }
    }

    private boolean repairItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            return false;
        }

        ItemMeta meta = item.getItemMeta();
        if (meta instanceof Damageable) {
            Damageable damageable = (Damageable) meta;
            if (damageable.hasDamage()) {
                damageable.setDamage(0);
                item.setItemMeta(meta);
                return true;
            }
        }
        return false;
    }
}