package com.dorox.pinapp.presentation.screen.user_posts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.dorox.pinapp.R
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.entity.Status
import com.dorox.pinapp.presentation.utils.toLongDateString
import com.dorox.pinapp.ui.theme.Black100
import com.dorox.pinapp.ui.theme.Blue50
import com.dorox.pinapp.ui.theme.CustomAlertDialog
import com.dorox.pinapp.ui.theme.CustomTextButton
import com.dorox.pinapp.ui.theme.ErrorButton
import com.dorox.pinapp.ui.theme.Gray200
import com.dorox.pinapp.ui.theme.Gray500
import com.dorox.pinapp.ui.theme.Gray550
import com.dorox.pinapp.ui.theme.Green200
import com.dorox.pinapp.ui.theme.LoadingIndicator
import com.dorox.pinapp.ui.theme.Orange300
import com.dorox.pinapp.ui.theme.Orange5
import com.dorox.pinapp.ui.theme.Red200
import com.dorox.pinapp.ui.theme.TextBoxWithStartIcon
import com.dorox.pinapp.ui.theme.White100

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsersPostsScreen(
    viewModel: UserPostsViewModel = hiltViewModel(),
    onBackIconClick: () -> Unit,
    onEditButtonClick: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()

    var openDialog by remember { mutableStateOf(false) }
    var postIdToDeleted by remember { mutableStateOf("") }
    var imageUrlToDeleted by remember { mutableStateOf("") }


//    LaunchedEffect(state.error) {
//        state.error?.let {
//        }
//    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            onBackIconClick()
                        }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_back),
                            contentDescription = null,
                            tint = Black100
                        )
                    }
                },
                title = {
                    Text(text = "Мои объявления")
                }
            )
        }
    ) { innerPadding ->

        if (openDialog) {
            CustomAlertDialog(
                onDismissRequest = {
                    openDialog = false
                },
                title = "Удаление",
                text = "Вы действительно хотите удалить выбранное объявление?",
                onCancelClick = {
                    openDialog = false
                },
                onConfirmClick = {
                    openDialog = false
                    viewModel.processCommand(
                        UserPostsCommand.DeletePost(
                            postId = postIdToDeleted,
                            imageUrl = imageUrlToDeleted
                        )
                    )
                    viewModel.refreshUserPosts()
                }
            )
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Orange5),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = state.posts,
                key = {it.postId }
            ) { post ->

                UserPostCard(
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                        .animateItem(),
                    post = post,
                    onEditButtonClick = {
                        onEditButtonClick(post.postId)
                    },
                    onDeleteButtonClick = {
                        postIdToDeleted = post.postId
                        imageUrlToDeleted = post.imageUrl
                        openDialog = true
                    }
                )
            }

            if (state.posts.isEmpty()) {
                item {
                    Text(
                        modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                        text = "Нет созданных объявлений",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }

            }

            if (state.isLoading && state.posts.isEmpty()) {
                item {
                    LoadingIndicator()
                }
            }

            if (state.error != null && state.posts.isEmpty()) {
                item {
                    ErrorButton(
                        errorText = state.error.toString(),
                        onRefreshButtonClick = {
                            viewModel.refreshUserPosts()
                        }
                    )
                }
            }
        }



    }
}

@Composable
private fun UserPostCard(
    modifier: Modifier = Modifier,
    post: Post,
    onEditButtonClick: () -> Unit,
    onDeleteButtonClick: () -> Unit,
) {
    Column(
        modifier = modifier
    ) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)),
        elevation = CardDefaults.cardElevation(4.dp,),
        colors = CardDefaults.cardColors(
            containerColor = White100
        ),
        shape = RoundedCornerShape(24.dp),
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val statusTextColor =
                    if (post.status == Status.FOUND.text) Green200
                    else Red200

                Box(
                    modifier = Modifier
                        .size(5.dp)
                        .clip(CircleShape)
                        .background(color = statusTextColor)
                        .padding(0.dp)
                        .align(Alignment.CenterVertically)
                )

                Spacer(Modifier.width(4.dp))

                TextBoxWithStartIcon(
                    text = post.status,
                    colorText = statusTextColor,
                    colorBackground = Color.Transparent,
                    horizontalDp = 0.dp,
                )

                Spacer(Modifier.width(8.dp))

                TextBoxWithStartIcon(
                    text = post.category,
                    colorText = Gray550,
                    colorBackground = Gray200,
                    horizontalDp = 8.dp,
                    verticalDp = 4.dp
                )

                TextBoxWithStartIcon(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    text = post.createdAt.toLongDateString(),
                    colorText = Gray500,
                    colorBackground = Color.Transparent,
                    horizontalDp = 0.dp,
                    contentAlignment = Alignment.TopEnd
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = post.title,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 2,
                fontWeight = FontWeight.Bold
            )

            if (post.description.isNotBlank()) {

                Spacer(Modifier.height(8.dp))

                Text(
                    text = post.description,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }


            if (post.imageUrl.isNotBlank()) {

                Spacer(Modifier.height(16.dp))

                Card(
                    modifier = modifier
                        .fillMaxWidth()
                        .heightIn(max = 400.dp)
                        .clip(RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(containerColor = Orange5)
                ) {
                    AsyncImage(
                        modifier = Modifier
                            .fillMaxWidth(),
                        model = post.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        placeholder = painterResource(R.drawable.ic_photo_250)
                    )

                }
            }

            Spacer(Modifier.height(16.dp))

            TextBoxWithStartIcon(
                text = post.address,
                colorText = Black100,
                colorBackground = Color.Transparent,
                horizontalDp = 0.dp,
                icon = ImageVector.vectorResource(R.drawable.ic_location_pin),
                tint = Black100,
                maxLines = 3
            )

            Spacer(Modifier.height(8.dp))

            TextBoxWithStartIcon(
                text = post.contact,
                colorText = Black100,
                colorBackground = Color.Transparent,
                horizontalDp = 0.dp,
                icon = ImageVector.vectorResource(R.drawable.ic_account_circle_24),
                tint = Black100
            )

            if (post.reward.isNotBlank()) {

                Spacer(Modifier.height(8.dp))

                TextBoxWithStartIcon(
                    text = stringResource(R.string.reward, post.reward),
                    colorText = Orange300,
                    //colorBackground = Orange10,
                    colorBackground = Color.Transparent,
                    horizontalDp = 0.dp,
                    icon = ImageVector.vectorResource(R.drawable.ic_money_bag),
                    tint = Orange300
                )
            }

        }
    }
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            CustomTextButton(
                modifier = Modifier.weight(1f),
                containerColor = Blue50.copy(alpha = 0.8f),
                contentColor = White100,
                onClick = {
                    onEditButtonClick()
                }
            ) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    imageVector = ImageVector.vectorResource(R.drawable.ic_edit),
                    contentDescription = null
                )
                Spacer(Modifier.width(4.dp))

                Text(
                    text = "Изменить",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            Spacer(Modifier.width(8.dp))

            CustomTextButton(
                modifier = Modifier.weight(1f),
                containerColor = Red200.copy(alpha = 0.8f),
                contentColor = White100,
                onClick = {
                    onDeleteButtonClick()
                }
            ) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    imageVector = ImageVector.vectorResource(R.drawable.ic_delete),
                    contentDescription = null,
                    tint = White100
                )
                Spacer(Modifier.width(4.dp))

                Text(
                    text = "Удалить",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}