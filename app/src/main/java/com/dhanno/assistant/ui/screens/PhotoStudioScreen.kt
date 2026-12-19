package com.dhanno.assistant.ui.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas as AndroidCanvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.dhanno.assistant.R
import android.content.Intent
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.dhanno.assistant.data.model.AppScreen
import com.dhanno.assistant.data.model.ServiceStatus
import com.dhanno.assistant.data.model.StudioPromptHistoryEntity
import com.dhanno.assistant.ui.components.DhannoCard
import com.dhanno.assistant.ui.components.ModuleTopBar
import com.dhanno.assistant.ui.components.StatusBadge
import com.dhanno.assistant.ui.components.TruthBanner
import com.dhanno.assistant.ui.theme.StatusBlocked

@Composable
fun PhotoStudioScreen(
    promptHistory: List<StudioPromptHistoryEntity>,
    onBack: () -> Unit,
    onSavePrompt: (String, String) -> Unit,
    onDeletePrompt: (StudioPromptHistoryEntity) -> Unit,
    onNotice: (String) -> Unit
) {
    BackHandler(onBack = onBack)
    var promptDraft by remember { mutableStateOf("") }
    var promptRatio by remember { mutableStateOf("1:1") }

    val context = LocalContext.current
    var originalBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var brightness by remember { mutableFloatStateOf(0f) }
    var saturation by remember { mutableFloatStateOf(1f) }
    var rotationDegrees by remember { mutableFloatStateOf(0f) }
    var preset by remember { mutableStateOf("NORMAL") }

    val editedBitmap = remember(originalBitmap, brightness, saturation, rotationDegrees, preset) {
        originalBitmap?.let { src ->
            applyLocalEdit(src, brightness, saturation, rotationDegrees, preset)
        }
    }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream)
            }
        }.onSuccess { bmp ->
            if (bmp != null) {
                originalBitmap = bmp
                brightness = 0f
                saturation = 1f
                rotationDegrees = 0f
                preset = "NORMAL"
                onNotice("फोटो लोड हो गई — लोकल एडिट तैयार हैं।")
            } else {
                onNotice("इस इमेज को पढ़ा नहीं जा सका।")
            }
        }.onFailure {
            onNotice("फोटो खोलने में त्रुटि: ${it.localizedMessage}")
        }
    }

    val saveLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("image/jpeg")
    ) { uri ->
        val bmp = editedBitmap ?: return@rememberLauncherForActivityResult
        if (uri == null) return@rememberLauncherForActivityResult
        runCatching {
            context.contentResolver.openOutputStream(uri)?.use { out ->
                bmp.compress(Bitmap.CompressFormat.JPEG, 92, out)
            }
        }.onSuccess {
            onNotice("संपादित फोटो सफलतापूर्वक सहेजी गई।")
        }.onFailure {
            onNotice("फोटो सेव करने में त्रुटि: ${it.localizedMessage}")
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ModuleTopBar(
            title = AppScreen.PHOTO.title,
            subtitle = "असली लोकल एडिटिंग • Zero-permission Photo Picker",
            status = ServiceStatus.LIMITED,
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Image(
                    painter = painterResource(R.drawable.img_studio_banner),
                    contentDescription = stringResource(R.string.cd_studio_banner),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(18.dp))
                )
            }

            item {
                TruthBanner(
                    text = "लोकल फोटो पिकर, ब्राइटनेस, सैचुरेशन, B&W/Sepia और रोटेशन WORKING हैं। AI इमेज जेनरेशन अभी NOT CONNECTED है (Firebase AI Logic आवश्यक)।",
                    status = ServiceStatus.LIMITED
                )
            }

            item {
                DhannoCard {
                    Button(
                        onClick = {
                            photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("photo_pick_button")
                    ) { Text("Photo Picker से फोटो चुनें") }

                    if (editedBitmap != null) {
                        Spacer(Modifier.height(12.dp))
                        Image(
                            bitmap = editedBitmap.asImageBitmap(),
                            contentDescription = "संपादित फोटो प्रीव्यू",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Spacer(Modifier.height(12.dp))
                        Text("चमक (Brightness): ${brightness.toInt()}", style = MaterialTheme.typography.bodySmall)
                        Slider(value = brightness, onValueChange = { brightness = it }, valueRange = -80f..80f)
                        Text("रंग (Saturation): ${String.format("%.2f", saturation)}", style = MaterialTheme.typography.bodySmall)
                        Slider(value = saturation, onValueChange = { saturation = it }, valueRange = 0f..2f)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("NORMAL", "BW", "SEPIA").forEach { p ->
                                FilterChip(selected = preset == p, onClick = { preset = p }, label = { Text(p) })
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { rotationDegrees = (rotationDegrees + 90f) % 360f },
                                modifier = Modifier.weight(1f).height(48.dp)
                            ) { Text("90° घुमाएँ") }
                            Button(
                                onClick = { saveLauncher.launch("dhanno_edited_${System.currentTimeMillis()}.jpg") },
                                modifier = Modifier.weight(1f).height(48.dp).testTag("photo_save_button")
                            ) { Text("JPEG सहेजें") }
                        }
                    }
                }
            }

            item {
                DhannoCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("AI Image Prompt Builder", style = MaterialTheme.typography.titleMedium)
                        StatusBadge(ServiceStatus.NOT_CONNECTED)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "असली AI इमेज बनाने के लिए Firebase AI Logic (+ Blaze प्लान) कनेक्ट होना जरूरी है। अभी आप प्रॉम्प्ट तैयार, सेव और शेयर कर सकते हैं — नकली आउटपुट नहीं दिखाया जाएगा।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = promptDraft,
                        onValueChange = { promptDraft = it },
                        label = { Text("इमेज प्रॉम्प्ट लिखें") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("photo_prompt_input"),
                        shape = RoundedCornerShape(14.dp)
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("1:1", "16:9", "9:16").forEach { r ->
                            FilterChip(selected = promptRatio == r, onClick = { promptRatio = r }, label = { Text(r) })
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                onSavePrompt(promptDraft, promptRatio)
                                promptDraft = ""
                            },
                            enabled = promptDraft.isNotBlank(),
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) { Text("प्रॉम्प्ट सहेजें") }
                        OutlinedButton(
                            onClick = {
                                val send = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, "[$promptRatio] $promptDraft")
                                }
                                runCatching { context.startActivity(Intent.createChooser(send, "प्रॉम्प्ट शेयर करें")) }
                            },
                            enabled = promptDraft.isNotBlank(),
                            modifier = Modifier.height(48.dp)
                        ) { Text("Share") }
                    }
                }
            }

            if (promptHistory.isNotEmpty()) {
                items(promptHistory, key = { it.id }) { h ->
                    DhannoCard {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${h.aspectRatio} • ${h.statusNote}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            IconButton(onClick = { onDeletePrompt(h) }) {
                                Icon(Icons.Default.Delete, contentDescription = "हटाएँ", tint = StatusBlocked)
                            }
                        }
                        Text(h.promptText, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

private fun applyLocalEdit(
    source: Bitmap,
    brightness: Float,
    saturation: Float,
    rotationDegrees: Float,
    preset: String
): Bitmap {
    val safeSource = if (rotationDegrees != 0f) {
        val matrix = Matrix().apply { postRotate(rotationDegrees) }
        Bitmap.createBitmap(source, 0, 0, source.width, source.height, matrix, true)
    } else source

    val out = Bitmap.createBitmap(safeSource.width, safeSource.height, Bitmap.Config.ARGB_8888)
    val canvas = AndroidCanvas(out)
    val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    val cm = ColorMatrix()
    when (preset) {
        "BW" -> cm.setSaturation(0f)
        "SEPIA" -> {
            cm.set(
                floatArrayOf(
                    0.393f, 0.769f, 0.189f, 0f, 0f,
                    0.349f, 0.686f, 0.168f, 0f, 0f,
                    0.272f, 0.534f, 0.131f, 0f, 0f,
                    0f, 0f, 0f, 1f, 0f
                )
            )
        }
        else -> cm.setSaturation(saturation)
    }
    val brightMatrix = ColorMatrix(
        floatArrayOf(
            1f, 0f, 0f, 0f, brightness,
            0f, 1f, 0f, 0f, brightness,
            0f, 0f, 1f, 0f, brightness,
            0f, 0f, 0f, 1f, 0f
        )
    )
    cm.postConcat(brightMatrix)
    paint.colorFilter = ColorMatrixColorFilter(cm)
    canvas.drawBitmap(safeSource, 0f, 0f, paint)
    return out
}
