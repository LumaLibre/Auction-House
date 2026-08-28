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

import ca.tweetzy.flight.utils.Common;
import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.ArrayList;
import java.util.List;

@UtilityClass
public final class Components {

	private final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.builder()
			.character(LegacyComponentSerializer.SECTION_CHAR)
			.hexColors()
			.useUnusualXRepeatedCharacterHexFormat()
			.build();

	public Component fromLegacy(final String text) {
		return LEGACY.deserialize(Common.colorize(text));
	}

	public Component itemName(final String text) {
		return fromLegacy(text).decoration(TextDecoration.ITALIC, false);
	}

	public Component itemLoreLine(final String text) {
		return fromLegacy(text)
				.colorIfAbsent(NamedTextColor.GRAY)
				.decoration(TextDecoration.ITALIC, false);
	}

	public List<Component> itemLore(final List<String> lines) {
		final List<Component> components = new ArrayList<>(lines.size());

		for (final String line : lines) {
			if (line == null || line.isEmpty()) continue;

			for (final String subLine : line.split("\n")) {
				if (subLine.isEmpty()) continue;
				components.add(itemLoreLine(subLine));
			}
		}

		return components;
	}

	public List<Component> lines(final List<String> lines) {
		final List<Component> components = new ArrayList<>(lines.size());

		for (final String line : lines)
			components.add(fromLegacy(line == null ? "" : line).decoration(TextDecoration.ITALIC, false));

		return components;
	}
}
