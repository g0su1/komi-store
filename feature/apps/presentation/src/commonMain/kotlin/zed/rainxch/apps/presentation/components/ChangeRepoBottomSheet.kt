package zed.rainxch.apps.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import zed.rainxch.apps.presentation.AppsAction
import zed.rainxch.apps.presentation.AppsState
import zed.rainxch.core.presentation.components.buttons.KomiButton
import zed.rainxch.core.presentation.components.buttons.KomiButtonVariant
import zed.rainxch.core.presentation.components.inputs.KomiTextField
import zed.rainxch.core.presentation.components.overlays.KomiSheet
import zed.rainxch.core.presentation.components.overlays.KomiSheetPlacement
import zed.rainxch.core.presentation.components.text.KomiText
import zed.rainxch.core.presentation.components.text.KomiTextRole
import zed.rainxch.core.presentation.locals.LocalPersonality
import zed.rainxch.githubstore.core.presentation.res.*

@Composable
fun ChangeRepoBottomSheet(
    state: AppsState,
    onAction: (AppsAction) -> Unit,
) {
    val app = state.changeRepoApp ?: return
    val colors = LocalPersonality.current.colors
    val isValidating = state.isValidatingChangeRepo

    KomiSheet(
        onDismiss = { if (!isValidating) onAction(AppsAction.OnDismissChangeRepo) },
        placement = KomiSheetPlacement.Bottom,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
        ) {
            KomiText(
                text = stringResource(Res.string.change_repo_title),
                role = KomiTextRole.CardTitle,
                color = colors.onSurface,
            )

            Spacer(Modifier.height(4.dp))

            KomiText(
                text = app.appName,
                role = KomiTextRole.Label,
                color = colors.onSurface,
            )

            KomiText(
                text = stringResource(Res.string.change_repo_current, app.repoOwner, app.repoName),
                role = KomiTextRole.Body,
                color = colors.onSurfaceVariant,
            )

            Spacer(Modifier.height(16.dp))

            KomiTextField(
                value = state.changeRepoUrl,
                onValueChange = { onAction(AppsAction.OnChangeRepoUrlChanged(it)) },
                modifier = Modifier.fillMaxWidth(),
                label = stringResource(Res.string.enter_repo_url),
                placeholder = stringResource(Res.string.repo_url_hint),
                error = state.changeRepoValidationError,
                enabled = !isValidating,
            )

            Spacer(Modifier.height(20.dp))

            KomiButton(
                onClick = { onAction(AppsAction.OnValidateAndChangeRepo) },
                label = if (isValidating) {
                    stringResource(Res.string.validating_repo)
                } else {
                    stringResource(Res.string.change_repo_save)
                },
                variant = KomiButtonVariant.Tonal,
                enabled = state.changeRepoUrl.isNotBlank() && !isValidating,
                loading = isValidating,
                modifier = Modifier.fillMaxWidth(),
            )

            if (state.changeRepoValidationStatus != null) {
                Spacer(Modifier.height(8.dp))
                KomiText(
                    text = state.changeRepoValidationStatus,
                    role = KomiTextRole.Body,
                    color = colors.onSurfaceVariant,
                )
            }
        }
    }
}
