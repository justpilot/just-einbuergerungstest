package io.justpilot.justeinbuergerung.ui.common

import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import io.justpilot.justeinbuergerung.domain.model.FederalState

/** The 16 federal states, alphabetically by German name, as a single-choice list. */
val federalStatesByName: List<FederalState> = FederalState.entries.sortedBy { it.germanName }

@Composable
fun FederalStateItem(state: FederalState, selected: Boolean, onClick: () -> Unit) {
    ListItem(
        selected = selected,
        onClick = onClick,
        leadingContent = { RadioButton(selected = selected, onClick = null) },
        colors = radioListItemColors(),
    ) { Text(state.germanName) }
}

/**
 * Colours for a list item with a radio button: the button shows the choice, so a selected item gets
 * no highlighted background, and the item takes the background it sits on (screen or dialog).
 */
@Composable
fun radioListItemColors(): ListItemColors = ListItemDefaults.colors(
    containerColor = Color.Transparent,
    selectedContainerColor = Color.Transparent,
    selectedContentColor = ListItemDefaults.contentColor,
)
