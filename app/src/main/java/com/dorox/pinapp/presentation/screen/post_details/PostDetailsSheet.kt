package com.dorox.pinapp.presentation.screen.post_details

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.net.Uri.*
import android.view.ContextMenu
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.Clipboard
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.dorox.pinapp.R
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.entity.Status
import com.dorox.pinapp.presentation.utils.toLongDateString
import com.dorox.pinapp.ui.theme.DeepBrown
import com.dorox.pinapp.ui.theme.Gray150
import com.dorox.pinapp.ui.theme.Gray200
import com.dorox.pinapp.ui.theme.Gray500
import com.dorox.pinapp.ui.theme.Gray550
import com.dorox.pinapp.ui.theme.Green100
import com.dorox.pinapp.ui.theme.Green200
import com.dorox.pinapp.ui.theme.LoadingIndicator
import com.dorox.pinapp.ui.theme.Orange300
import com.dorox.pinapp.ui.theme.Orange5
import com.dorox.pinapp.ui.theme.Red150
import com.dorox.pinapp.ui.theme.Red200
import com.dorox.pinapp.ui.theme.TextBoxWithStartAndEndIcons
import com.dorox.pinapp.ui.theme.TextBoxWithStartIcon
import com.dorox.pinapp.ui.theme.White100
import com.squareup.okhttp.Address
import kotlinx.coroutines.launch
import me.saket.telephoto.zoomable.coil3.ZoomableAsyncImage
import kotlin.math.abs
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailsSheet(
    modifier: Modifier = Modifier,
    viewModel: PostDetailsViewModel = hiltViewModel(),
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentPost = state.post

    val showFullScreenImage = remember { mutableStateOf(false) }


//    val mapAppPicker = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.,
//        onResult = { uri ->
//            uri?.let {
//                viewModel.processCommand(EditPostCommand.AddImage(uri = it))
//            }
//        }
//    )

    if (showFullScreenImage.value) {
        FullScreenImage(
            imageUrl = currentPost.imageUrl,
            onDismiss = {
                showFullScreenImage.value = false
            }
        )
    }

    when {
        state.isLoading -> LoadingIndicator()
        state.isLoaded -> PostCardDetails(
            currentPost = currentPost,
            onImageClick = {
                showFullScreenImage.value = true
            }
        )
        else -> {}
    }

}

@Composable
fun PostCardDetails(
    modifier: Modifier = Modifier,
    currentPost: Post,
    onImageClick: () -> Unit,
) {

    val clipboard = LocalClipboard.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
    ) {
        // Строка - статус, категория, дата

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val statusBackgroundColor = if (currentPost.status == Status.FOUND.text) Green100 else Red150
            val statusTextColor = if (statusBackgroundColor == Green100) Green200 else Red200

            Row() {
                TextBoxWithStartIcon(
                    text = currentPost.status,
                    horizontalDp = 8.dp,
                    verticalDp = 4.dp,
                    colorText = statusTextColor,
                    colorBackground = statusBackgroundColor,
                )

                Spacer(Modifier.width(8.dp))

                TextBoxWithStartIcon(
                    text = currentPost.category,
                    horizontalDp = 8.dp,
                    verticalDp = 4.dp,
                    colorText = Gray500,
                    colorBackground = Gray200,
                )
            }

            TextBoxWithStartIcon(
                text = currentPost.createdAt.toLongDateString(),
                colorText = Gray500,
                colorBackground = Color.Transparent,
                horizontalDp = 0.dp,
            )
        }
        Spacer(Modifier.height(16.dp))

        // Поле с заголовком и описанием
        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = currentPost.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
            if (currentPost.description != "") {

                Spacer(Modifier.height(16.dp))

                Text(
                    text = currentPost.description,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        // Изображение
        if (currentPost.imageUrl.isNotEmpty()) {
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .heightIn(max = 200.dp)
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onImageClick()
                            },
                        model = currentPost.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.FillWidth,
                        placeholder = painterResource(R.drawable.ic_photo_250),
                        error = painterResource(R.drawable.ic_clear),
                    )
                    Box(
                        modifier = Modifier
                            .padding(8.dp)
                            .size(32.dp)
                            .align(Alignment.BottomEnd)
                            .background(color = Orange5, shape = CircleShape)
                            .clip(CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(20.dp),
                            imageVector = ImageVector.vectorResource(R.drawable.ic_zoom),
                            contentDescription = null,
                            tint = Orange300
                        )
                    }
                }

            }
            Spacer(Modifier.height(8.dp))
        }

        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = White100
            )
        ) {
            TextBoxWithStartAndEndIcons(
                titleText = stringResource(R.string.address),
                titleColor = DeepBrown,
                descriptionText = currentPost.address,
                startIcon = ImageVector.vectorResource(R.drawable.ic_location_pin),
                startIconColor = Orange300,
                startIconBackgroundColor = Orange5,
                startIconSize = 24.dp,
                endIcon = ImageVector.vectorResource(R.drawable.ic_map),
                endIconColor = Orange300,
                endIconSize = 24.dp,
                verticalDp = 8.dp,
                isEndIconClickEnabled = true,
                onEndIconClick = {
                    scope.launch {
                        openMapWithAddress(
                            context = context,
                            text = currentPost.address,
                            clipboard = clipboard
                        )
                    }
                }
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = Orange5, thickness = 2.dp
            )

            TextBoxWithStartAndEndIcons(
                modifier = Modifier,
                titleText = stringResource(R.string.contact),
                titleColor = DeepBrown,
                descriptionText = currentPost.contact,
                startIcon = ImageVector.vectorResource(R.drawable.ic_account_circle_24),
                startIconColor = Orange300,
                startIconBackgroundColor = Orange5,
                startIconSize = 24.dp,
                endIcon = ImageVector.vectorResource(R.drawable.ic_content_copy),
                endIconColor = Orange300,
                verticalDp = 8.dp,
                isEndIconClickEnabled = true,
                onEndIconClick = {
                    scope.launch {
                        copyTextToClipboard(
                            context = context,
                            text = currentPost.contact,
                            clipboard = clipboard
                        )
                        Toast.makeText(context, "Контакт скопирован", Toast.LENGTH_SHORT).show()
                    }
                }
            )


            if (currentPost.reward.isNotEmpty()) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = Orange5, thickness = 2.dp
                )
                TextBoxWithStartAndEndIcons(
                    modifier = Modifier,
                    titleText = stringResource(R.string.reward_text),
                    titleColor = DeepBrown,
                    descriptionText = "${currentPost.reward} ₽",
                    startIcon = ImageVector.vectorResource(R.drawable.ic_money_bag),
                    startIconColor = Orange300,
                    startIconBackgroundColor = Orange5,
                    startIconSize = 24.dp,
                    verticalDp = 8.dp,
                )
            }
        }
    }
}

// Открытие фото на весь экран
@Composable
fun FullScreenImage(
    imageUrl: String,
    onDismiss: () -> Unit,
) {

    var offsetY by remember { mutableFloatStateOf(0f) }

    val threshold = with(LocalDensity.current) { 100.dp.toPx() }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Orange5)
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = {
                                if (abs(offsetY) > threshold)
                                    onDismiss()
                                offsetY = 0f
                            }
                        ) { change, dragAmount ->
                            offsetY += dragAmount.y
                            change.consume()
                        }
                    }

            ) {
                ZoomableAsyncImage(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            translationY = offsetY
                        },
                    model = imageUrl,
                    //state = imageState,
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                )

                IconButton(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp),
                    onClick = onDismiss
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_clear),
                        contentDescription = null,
                        tint = Orange300
                    )
                }
            }
    }
}
private suspend fun copyTextToClipboard(context: Context, text: String, clipboard: Clipboard) {
    val clipData = ClipData.newPlainText("", text)
    val clipEntry = ClipEntry(clipData)
    clipboard.setClipEntry(clipEntry)
}

suspend fun openMapWithAddress(context: Context, text: String, clipboard: Clipboard) {
    // Копирование адреса
    copyTextToClipboard(
        context = context,
        text = text,
        clipboard = clipboard
    )
    // Создание geo Intent
    val geoUri = "geo:0,0?q=${encode(text)}".toUri()
    val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)

    // Проверить есть ли нужнные приложения
    if (mapIntent.resolveActivity(context.packageManager) == null) {
        Toast.makeText(context, "Приложения с картами не найдены", Toast.LENGTH_SHORT).show()
    }

    // Показать окно выбора карт
    val chooseMap = Intent.createChooser(mapIntent, "Выберите приложение")
    context.startActivity(chooseMap)
}
