package net.dxzzz.skinsrestorerlink2npc;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class SkinPlaceholderExpansion extends PlaceholderExpansion {

    private static SkinPlaceholderExpansion instance;
    private static String identifier;
    private static JavaPlugin plugin = JavaPlugin.getProvidingPlugin(SkinPlaceholderExpansion.class);

    public static SkinPlaceholderExpansion getInstance() {
        if (instance == null) {
            instance = new SkinPlaceholderExpansion("dxzskins");
        }
        return instance;
    }

    public SkinPlaceholderExpansion(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String getIdentifier() {
        return identifier;
    }

    @Override
    public String getAuthor() {
        return "Wyuu101";
    }

    @Override
    public String getVersion() {
        return "1.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, String identifier) {
        if (identifier.startsWith("amount")) {
            String[] parts = identifier.split("_");
            if (parts.length < 2) {
                return null;
            } else {
                String skinTag = parts[1];
                PermissionManager permissionManager = new PermissionManager(player, plugin);
                List<String> havingPermission = permissionManager.getUsingPermissions("dxzskins.have");
                List<String> usingPermissions = permissionManager.getUsingPermissions("dxzskins.using");
                if (skinTag.equalsIgnoreCase("empty")) {
                    if (usingPermissions.isEmpty()) {
                        return "64";
                    } else {
                        return "2";
                    }
                } else {
                    if (usingPermissions.contains("dxzskins.using." + skinTag)) {
                        return "64";
                    }
                    if (havingPermission.contains("dxzskins.have." + skinTag)) {
                        return "2";
                    }
                    return "1";
                }
            }
        } else if (identifier.startsWith("state")) {
            String[] parts = identifier.split("_");
            if (parts.length < 2) {
                return "错误的ID";
            } else {
                String skinTag = parts[1];
                PermissionManager permissionManager = new PermissionManager(player, plugin);
                List<String> havingPermission = permissionManager.getUsingPermissions("dxzskins.have");
                List<String> usingPermissions = permissionManager.getUsingPermissions("dxzskins.using");
                if (skinTag.equalsIgnoreCase("empty")) {
                    if (usingPermissions.isEmpty()) {
                        return "§a§l✔已选择";
                    } else {
                        return "§a§l✔点击选择";
                    }
                } else {
                    if (usingPermissions.contains("dxzskins.using." + skinTag)) {
                        return "§a§l✔已选择";
                    }
                    if (havingPermission.contains("dxzskins.have." + skinTag)) {
                        return "§a§l✔点击选择";
                    }
                    return "错误的ID";
                }
            }
        }else if(identifier.startsWith("enchant")) {
            String[] parts = identifier.split("_");
            if (parts.length < 2) {
                return "0";
            } else {
                String skinTag = parts[1];
                PermissionManager permissionManager = new PermissionManager(player, plugin);
                List<String> havingPermission = permissionManager.getUsingPermissions("dxzskins.have");
                List<String> usingPermissions = permissionManager.getUsingPermissions("dxzskins.using");
                if(skinTag.equalsIgnoreCase("empty")) {
                    if(usingPermissions.isEmpty()) {
                        return "1";
                    }
                    else {
                        return "0";
                    }
                }
                else {
                    if (usingPermissions.contains("dxzskins.using." + skinTag)) {
                        return "1";
                    }
                    if (havingPermission.contains("dxzskins.have." + skinTag)) {
                        return "0";
                    }
                    return "0";
                }
            }
        }
        else{
            return null;
        }
    }
}
