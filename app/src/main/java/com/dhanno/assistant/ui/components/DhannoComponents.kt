package com.dhanno.assistant.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.R
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.ui.theme.StatusBlocked
import com.dhanno.assistant.ui.theme.StatusBlockedBg
import com.dhanno.assistant.ui.theme.StatusDemo
import com.dhanno.assistant.ui.theme.StatusDemoBg
import com.dhanno.assistant.ui.theme.StatusLimited
import com.dhanno.assistant.ui.theme.StatusLimitedBg
import com.dhanno.assistant.ui.theme.StatusOffline
import com.dhanno.assistant.ui.theme.StatusOfflineBg
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.dhanno.assistant.data.model.AvatarVisualState
import com.dhanno.assistant.ui.theme.DhannoBlue
import com.dhanno.assistant.ui.theme.DhannoPurple
import com.dhanno.assistant.ui.theme.StatusWorking
import com.dhanno.assistant.ui.theme.StatusWorkingBg

@Composable
fun StatusBadge(
    status: ServiceStatus,
    modifier: Modifier = Modifier
) {
    val (fg, bg) = when (status) {
        ServiceStatus.WORKING -> StatusWorking to StatusWorkingBg
        ServiceStatus.LIMITED -> StatusLimited to StatusLimitedBg
        ServiceStatus.DEMO_ONLY -> StatusDemo to StatusDemoBg
        ServiceStatus.NOT_CONNECTED -> StatusOffline to StatusOfflineBg
        ServiceStatus.BLOCKED -> StatusBlocked to StatusBlockedBg
    }
    Surface(
        modifier = modifier,
        color = bg,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(fg)
            )
            Text(
                text = status.label,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun TruthBanner(
    text: String,
    status: ServiceStatus = ServiceStatus.LIMITED,
    modifier: Modifier = Modifier
) {
    val (fg, bg, icon) = when (status) {
        ServiceStatus.BLOCKED -> Triple(StatusBlocked, StatusBlockedBg, Icons.Default.Warning)
        ServiceStatus.DEMO_ONLY -> Triple(StatusDemo, StatusDemoBg, Icons.Default.Info)
        ServiceStatus.NOT_CONNECTED -> Triple(StatusOffline, StatusOfflineBg, Icons.Default.Shield)
        ServiceStatus.WORKING -> Triple(StatusWorking, StatusWorkingBg, Icons.Default.Shield)
        ServiceStatus.LIMITED -> Triple(StatusLimited, StatusLimitedBg, Icons.Default.Info)
    }
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = bg,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = status.label,
                tint = fg,
                modifier = Modifier.size(18.dp).padding(top = 1.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun DhannoCard(
    modifier: Modifier = Modifier,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    val border = BorderStroke(1.dp, borderColor)
    if (onClick != null) {
        Card(
            onClick = onClick,
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = colors,
            border = border
        ) {
            Column(modifier = Modifier.padding(16.dp), content = content)
        }
    } else {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = colors,
            border = border
        ) {
            Column(modifier = Modifier.padding(16.dp), content = content)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleTopBar(
    title: String,
    subtitle: String,
    status: ServiceStatus,
    onBack: () -> Unit,
    actions: @Composable () -> Unit = {}
) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        navigationIcon = {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("module_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_back),
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        },
        title = {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    StatusBadge(status = status)
                }
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        },
        actions = { actions() }
    )
}

@Composable
fun SectionHeader(title: String, actionText: String? = null, onAction: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        if (actionText != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionText, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun EmptyStateView(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(Modifier.height(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ApprovalDialog(
    title: String,
    details: String,
    confirmLabel: String = stringResource(R.string.action_approve),
    isDestructive: Boolean = false,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        icon = {
            Icon(
                imageVector = if (isDestructive) Icons.Default.Warning else Icons.Default.Shield,
                contentDescription = null,
                tint = if (isDestructive) StatusBlocked else StatusLimited
            )
        },
        title = { Text(title, color = MaterialTheme.colorScheme.onSurface) },
        text = { Text(details, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDestructive) StatusBlocked else MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.testTag("approval_confirm_button")
            ) {
                Text(confirmLabel)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("approval_cancel_button")
            ) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

/**
 * Holographic AI avatar orb with explicit AI-character identity and visual states:
 * IDLE, LISTENING, THINKING, SPEAKING.
 */
@Composable
fun DhannoAvatarOrb(
    state: AvatarVisualState,
    sizeDp: Int = 88,
    showCaption: Boolean = true,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "dhanno_avatar_orb")
    val pulse by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (state) {
                    AvatarVisualState.SPEAKING -> 420
                    AvatarVisualState.LISTENING -> 620
                    AvatarVisualState.THINKING -> 900
                    AvatarVisualState.IDLE -> 1800
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "orb_pulse"
    )
    val sweepAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orb_sweep"
    )

    val ringColor = when (state) {
        AvatarVisualState.LISTENING -> DhannoBlue
        AvatarVisualState.THINKING -> StatusLimited
        AvatarVisualState.SPEAKING -> StatusWorking
        AvatarVisualState.IDLE -> DhannoPurple
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier.size(sizeDp.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val radius = size.minDimension / 2f
                val glowRadius = radius * (if (state == AvatarVisualState.IDLE) 0.95f else pulse.coerceAtMost(1.0f))
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ringColor.copy(alpha = 0.38f), Color.Transparent),
                        center = center,
                        radius = radius
                    ),
                    radius = glowRadius
                )
                drawCircle(
                    color = ringColor.copy(alpha = 0.5f),
                    radius = radius * 0.86f,
                    style = Stroke(width = 3f)
                )
                if (state == AvatarVisualState.THINKING || state == AvatarVisualState.SPEAKING || state == AvatarVisualState.LISTENING) {
                    drawArc(
                        color = ringColor,
                        startAngle = sweepAngle,
                        sweepAngle = if (state == AvatarVisualState.THINKING) 120f else 220f,
                        useCenter = false,
                        topLeft = Offset(size.width * 0.06f, size.height * 0.06f),
                        size = androidx.compose.ui.geometry.Size(size.width * 0.88f, size.height * 0.88f),
                        style = Stroke(width = 5f)
                    )
                }
            }
            Image(
                painter = painterResource(R.drawable.img_dhanno_avatar),
                contentDescription = "DHANNO AI काल्पनिक डिजिटल अवतार (${state.labelHi})",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size((sizeDp * 0.72f).dp)
                    .clip(CircleShape)
            )
        }
        if (showCaption) {
            Surface(
                color = ringColor.copy(alpha = 0.16f),
                shape = RoundedCornerShape(999.dp),
                border = BorderStroke(1.dp, ringColor.copy(alpha = 0.4f))
            ) {
                Text(
                    text = "AI Character • ${state.labelHi}",
                    style = MaterialTheme.typography.labelSmall,
                    color = ringColor,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
fun ConnectionStatusChip(
    isOnline: Boolean,
    queuedCount: Int = 0,
    modifier: Modifier = Modifier
) {
    val fg = if (isOnline) StatusWorking else StatusLimited
    val bg = if (isOnline) StatusWorkingBg else StatusLimitedBg
    val text = when {
        isOnline && queuedCount > 0 -> "ONLINE • $queuedCount कतार"
        isOnline -> "ONLINE"
        queuedCount > 0 -> "OFFLINE • $queuedCount कतार"
        else -> "OFFLINE"
    }
    Surface(
        modifier = modifier,
        color = bg,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, fg.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(fg)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

