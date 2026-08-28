/*
 * Auction House
 * Copyright 2018-2022 Kiran Hart
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package ca.tweetzy.auctionhouse.helpers;

import ca.tweetzy.flight.comp.enums.CompMaterial;
import ca.tweetzy.flight.hooks.PlaceholderAPIHook;
import ca.tweetzy.flight.utils.QuickItem;
import lombok.NonNull;
import net.kyori.adventure.text.Component;
import org.bukkit.Color;
import org.bukkit.OfflinePlayer;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A drop in replacement for {@link QuickItem} that renders the display name and lore as
 * adventure components.
 */
public final class ComponentItem {

	private final QuickItem delegate;

	private ItemStack sourceItem;

	private Component name;

	private final List<Component> lores = new ArrayList<>();

	private ComponentItem(@NonNull final QuickItem delegate) {
		this.delegate = delegate;
	}

	public ComponentItem item(final ItemStack item) {
		this.sourceItem = item;
		this.delegate.item(item);
		return this;
	}

	public ComponentItem meta(final ItemMeta meta) {
		this.delegate.meta(meta);
		return this;
	}

	public ComponentItem material(final CompMaterial material) {
		this.delegate.material(material);
		return this;
	}

	public ComponentItem amount(final int amount) {
		this.delegate.amount(amount);
		return this;
	}

	public ComponentItem name(final String name) {
		this.name = name == null || name.isEmpty() ? null : Components.itemName(name);
		return this;
	}

	public ComponentItem name(final Component name) {
		this.name = name;
		return this;
	}

	public ComponentItem clearLore() {
		this.lores.clear();
		return this;
	}

	public ComponentItem lore(final String... lore) {
		return this.lore(Arrays.asList(lore));
	}

	public ComponentItem lore(final List<String> lore) {
		this.lores.addAll(Components.itemLore(lore));
		return this;
	}

	public ComponentItem lore(final Player player, final String... lore) {
		return this.lore(player, Arrays.asList(lore));
	}

	public ComponentItem lore(final Player player, final List<String> lore) {
		return this.lore(player == null ? lore : PlaceholderAPIHook.tryReplace(player, lore));
	}

	public ComponentItem lore(final Component... lore) {
		this.lores.addAll(Arrays.asList(lore));
		return this;
	}

	public ComponentItem loreComponents(final List<Component> lore) {
		this.lores.addAll(lore);
		return this;
	}

	public ComponentItem enchant(final Enchantment enchantment) {
		this.delegate.enchant(enchantment);
		return this;
	}

	public ComponentItem enchant(final Enchantment enchantment, final int level) {
		this.delegate.enchant(enchantment, level);
		return this;
	}

	public ComponentItem flags(final ItemFlag... flags) {
		this.delegate.flags(flags);
		return this;
	}

	public ComponentItem unbreakable(final boolean unbreakable) {
		this.delegate.unbreakable(unbreakable);
		return this;
	}

	public ComponentItem color(final Color color) {
		this.delegate.color(color);
		return this;
	}

	public ComponentItem hideTags(final boolean hideTags) {
		this.delegate.hideTags(hideTags);
		return this;
	}

	public ComponentItem modelData(final int modelData) {
		this.delegate.modelData(modelData);
		return this;
	}

	public ComponentItem glow(final boolean glow) {
		this.delegate.glow(glow);
		return this;
	}

	public ComponentItem tag(final String key, final String value) {
		this.delegate.tag(key, value);
		return this;
	}

	/**
	 * Builds the item, applying the name and lore as components.
	 *
	 * @return the finished item
	 */
	public ItemStack make() {
		final ItemStack item = this.delegate.make();
		if (item == null) return null;

		final ItemMeta meta = item.getItemMeta();

		if (meta == null) return item; // air

		if (this.name != null)
			meta.displayName(this.name);

		final List<Component> lore = new ArrayList<>();

		if (this.sourceItem != null && this.sourceItem.hasItemMeta()) {
			final List<Component> existing = this.sourceItem.getItemMeta().lore();
			if (existing != null) lore.addAll(existing);
		}

		lore.addAll(this.lores);
		meta.lore(lore.isEmpty() ? null : lore);

		item.setItemMeta(meta);
		return item;
	}


	public static ItemStack bg(final ItemStack item) {
		return of(item).name(" ").clearLore().make();
	}

	public static ItemStack bg(final String item) {
		return of(item).name(" ").clearLore().make();
	}

	public static ComponentItem of(final CompMaterial material, final String name, @NonNull final String... lore) {
		return of(material).name(name).lore(lore).hideTags(true);
	}

	public static ComponentItem of(final String material) {
		return new ComponentItem(QuickItem.of(material));
	}

	public static ComponentItem of(final ItemStack item) {
		final ComponentItem componentItem = new ComponentItem(QuickItem.of(item));
		componentItem.sourceItem = item;
		return componentItem;
	}

	public static ComponentItem of(final CompMaterial mat) {
		return new ComponentItem(QuickItem.of(mat));
	}

	public static ComponentItem of(final OfflinePlayer player) {
		return new ComponentItem(QuickItem.of(player));
	}
}
