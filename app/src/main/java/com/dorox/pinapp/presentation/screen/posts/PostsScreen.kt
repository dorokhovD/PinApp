package com.dorox.pinapp.presentation.screen.posts

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.dorox.pinapp.R
import com.dorox.pinapp.domain.entity.Category
import com.dorox.pinapp.domain.entity.Post
import com.dorox.pinapp.domain.entity.Status
import com.dorox.pinapp.presentation.screen.post_details.PostDetailsSheet
import com.dorox.pinapp.presentation.screen.post_details.PostDetailsViewModel
import com.dorox.pinapp.presentation.screen.select_city.SelectCitySheet
import com.dorox.pinapp.presentation.utils.toShortDateString
import com.dorox.pinapp.ui.theme.Black100
import com.dorox.pinapp.ui.theme.CategoryColorPairs
import com.dorox.pinapp.ui.theme.CustomErrorDialog
import com.dorox.pinapp.ui.theme.CustomOutlinedTextField
import com.dorox.pinapp.ui.theme.DarkUmber
import com.dorox.pinapp.ui.theme.DeepBrown
import com.dorox.pinapp.ui.theme.ErrorButton
import com.dorox.pinapp.ui.theme.Gray500
import com.dorox.pinapp.ui.theme.Gray550
import com.dorox.pinapp.ui.theme.Green100
import com.dorox.pinapp.ui.theme.Green200
import com.dorox.pinapp.ui.theme.LoadingIndicator
import com.dorox.pinapp.ui.theme.Orange300
import com.dorox.pinapp.ui.theme.Orange5
import com.dorox.pinapp.ui.theme.Red100
import com.dorox.pinapp.ui.theme.Red200
import com.dorox.pinapp.ui.theme.TextBoxWithStartIcon
import com.dorox.pinapp.ui.theme.White100
import com.dorox.pinapp.ui.theme.selectButtonColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsScreen(
    postsViewModel: PostsViewModel = hiltViewModel(),
    onCreatePostClick: () -> Unit,
    postDetailsViewModel: PostDetailsViewModel = hiltViewModel(),
    navController: NavController,
) {

    val state by postsViewModel.state.collectAsStateWithLifecycle()
    val postDetailsState by postDetailsViewModel.state.collectAsState()

    val bottomSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )
    var showBottomSheetPostDetails by remember { mutableStateOf(false) }
    var showBottomSheetSelectCity by remember { mutableStateOf(false) }
    var showBottomSheetSelectCategory by remember { mutableStateOf(false) }
    var showBottomSheetSelectStatus by remember { mutableStateOf(false) }


    var showErrorDialog by remember { mutableStateOf(false) }

    val pullToRefreshState = rememberPullToRefreshState()
    val isRefreshing by postsViewModel.isRefreshing.collectAsState()

    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val listState = rememberLazyListState()

    LaunchedEffect(postDetailsState.error) {
        if (postDetailsState.error != null) {
            showErrorDialog = true
        }
    }
//    LaunchedEffect(Unit) {
//        navController.currentBackStackEntry
//            ?.savedStateHandle
//            ?.getStateFlow("scrollToTop", false)
//            ?.collect { isScrolled ->
//                if (isScrolled) {
//                    listState.animateScrollToItem(0)
//                    navController.currentBackStackEntry?.savedStateHandle?.set("scrollToTop", false)
//                }
//            }
//    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = Orange5,
        topBar = {
            PostsScreenTopAppBar(
                scrollBehavior = scrollBehavior,
                value = state.query,
                onValueChange = { query ->
                    postsViewModel.processCommand(PostsCommand.InputSearchQuery(query))
                },
                isQueryNotEmpty = state.query.isNotEmpty(),
                onClearQueryClick = {
                    postsViewModel.processCommand(PostsCommand.ClearQuery)
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onCreatePostClick()
                },
                containerColor = Color.White,
                contentColor = Orange300,
                shape = CircleShape,
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_add_ad),
                    contentDescription = null
                )
            }
        },

    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
        ) {

            LazyRow(
                modifier = Modifier

                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top,
            ) {
                item {
                    SelectButton(
                        modifier = Modifier.wrapContentWidth(),
                        onButtonClick = {
                            showBottomSheetSelectCity = true
                        },
                        onClearIconClick = {
                            postsViewModel.processCommand(PostsCommand.ClearCity)
                        },
                        text = state.cityDisplayText,
                        isSelected = state.isCitySelected
                    )
                }

                item {
                    SelectButton(
                        onButtonClick = {
                            showBottomSheetSelectCategory = true
                        },
                        onClearIconClick = {
                            postsViewModel.processCommand(PostsCommand.ClearCategory)
                        },
                        text = state.categoryDisplayText,
                        isSelected = state.isCategorySelected
                    )
                }

                item {
                    SelectButton(
                        onButtonClick = {
                            showBottomSheetSelectStatus = true
                        },
                        onClearIconClick = {
                            postsViewModel.processCommand(PostsCommand.ClearStatus)
                        },
                        text = state.statusDisplayText,
                        isSelected = state.isStatusSelected
                    )
                }


            }

            PullToRefreshBox(
                modifier = Modifier,
                isRefreshing = isRefreshing,
                onRefresh = {
                    postsViewModel.processCommand(PostsCommand.RefreshPosts)
                },
                state = pullToRefreshState,
                indicator = {
                    Indicator(
                        modifier = Modifier.align(Alignment.TopCenter),
                        state = pullToRefreshState,
                        isRefreshing = isRefreshing,
                        color = Orange300,
                        containerColor = White100
                    )
                }
            ) {

                if (state.isLoading && state.posts.isEmpty()) {
                    LoadingIndicator()
                }


                if (state.error != null && state.posts.isEmpty()) {
                    ErrorButton(
                        errorText = state.error.toString(),
                        onRefreshButtonClick = {
                            postsViewModel.processCommand(PostsCommand.RefreshPosts)
                        }
                    )
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth(),
                    state = listState
                ) {

                    if (state.filteredPosts.isEmpty() && !state.isLoading) {
                        item {
                            Text(
                                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                                text = "Объявления не найдены",
                                style = MaterialTheme.typography.bodyLarge,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    items(
                        items = state.filteredPosts,
                        key = { it.postId }
                    ) { post ->
                        PostCard(
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
                            onPostClick = {
                                postDetailsViewModel.loadPostDetails(post.postId)
                                if (!showErrorDialog) {
                                    showBottomSheetPostDetails = true
                                }

                            },
                            post = post,
                        )
                    }

                }

                if (showErrorDialog) {
                    CustomErrorDialog(
                        onDismissRequest = {
                            postDetailsViewModel.clearError()
                            showErrorDialog = false
                            showBottomSheetPostDetails = false
                        },
                        title = "Ошибка",
                        text = "Объявление не найдено или было удалено",
                        showRefreshButton = true,
                        onRefreshButtonClick = {
                            postDetailsViewModel.clearError()
                            showErrorDialog = false
                            showBottomSheetPostDetails = false
                            postsViewModel.processCommand(PostsCommand.RefreshPosts)
                        }
                    )
                }

                if (showBottomSheetPostDetails && !showErrorDialog) {
                    ModalBottomSheet(
                        onDismissRequest = {
                            postDetailsViewModel.clearPostDetails()
                            showBottomSheetPostDetails = false
                        },
                        containerColor = White100,
                        sheetState = bottomSheetState,
                        contentWindowInsets = { WindowInsets.systemBars.only(WindowInsetsSides.Bottom) }
                    ) {
                        PostDetailsSheet(
                            viewModel = postDetailsViewModel
                        )
                    }
                }
                if (showBottomSheetSelectCity) {
                    ModalBottomSheet(
                        onDismissRequest = {
                            showBottomSheetSelectCity = false
                        },
                        containerColor = Orange5,
                        sheetState = bottomSheetState,
                        contentWindowInsets = { WindowInsets.systemBars.only(WindowInsetsSides.Bottom) }
                    ) {
                        SelectCitySheet(
                            onCitySelect = { city ->
                                postsViewModel.processCommand(PostsCommand.SelectCity(city = city))
                                showBottomSheetSelectCity = false
                            }
                        )
                    }
                }
                if (showBottomSheetSelectCategory) {
                    ModalBottomSheet(
                        onDismissRequest = {
                            showBottomSheetSelectCategory = false
                        },
                        containerColor = Orange5,
                        sheetState = bottomSheetState,
                        contentWindowInsets = { WindowInsets.systemBars.only(WindowInsetsSides.Bottom) }
                    ) {
                        SelectCategorySheet(
                            onSelectCategoryClick = { category ->
                                postsViewModel.processCommand(PostsCommand.SelectCategory(category = category))
                                showBottomSheetSelectCategory = false
                            }
                        )
                    }
                }
                if (showBottomSheetSelectStatus) {
                    ModalBottomSheet(
                        onDismissRequest = {
                            showBottomSheetSelectStatus = false
                        },
                        containerColor = Orange5,
                        sheetState = bottomSheetState,
                        contentWindowInsets = { WindowInsets.systemBars.only(WindowInsetsSides.Bottom) }
                    ) {
                        SelectStatusSheet(
                            onSelectStatusClick = {status ->
                                postsViewModel.processCommand(PostsCommand.SelectStatus(status = status))
                                showBottomSheetSelectStatus = false
                            },
                            //selectedItem = state.selectedStatus
                        )
                    }
                }
            }
        }
    }
}



@Composable
private fun SelectButton(
    modifier: Modifier = Modifier,
    onButtonClick: () -> Unit,
    text: String,
    isSelected: Boolean,
    onClearIconClick: () -> Unit
) {

    val colors = selectButtonColors(isSelected)

    TextButton(
        modifier = modifier,
        onClick = onButtonClick,
        shape =  RoundedCornerShape(24.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.background,
            contentColor = colors.text
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = text,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    maxLines = 2,
                    textAlign = TextAlign.Center
                )
            }

            //Spacer(Modifier.width(4.dp))

            Column(
                horizontalAlignment = Alignment.End
            ) {
                if (isSelected) {
                    Icon(
                        modifier = Modifier
                            .clickable {
                                onClearIconClick()
                            },
                        imageVector = ImageVector.vectorResource(R.drawable.ic_clear),
                        contentDescription = null,
                        tint = White100
                    )
                } else {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_drop_down),
                        contentDescription = null,
                        tint = Gray500
                    )
                }
            }
        }
    }
}

@Composable
private fun SelectStatusSheet(
    onSelectStatusClick: (Status) -> Unit,
    //selectedItem: Status
) {
    val statusList = Status.entries.filter {
        it != Status.NOT_SELECTED
    }.toList()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(color = White100)
    ) {
        statusList.forEach { status ->

            //val boxColor = selectSheetColors(selectedItem == status)
            Box(
                modifier = Modifier.fillMaxWidth()
                    //.clip(RoundedCornerShape(24.dp))
                    //.background(color = boxColor.background)

                    .clickable {
                        onSelectStatusClick(status)
                    },
            ) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp, horizontal = 16.dp),
                    text = status.text,
                    color = DarkUmber
                )
            }

            HorizontalDivider(
                color = Orange5,
                thickness = 2.dp
            )
        }
    }
}

@Composable
private fun SelectCategorySheet(
    onSelectCategoryClick: (Category) -> Unit,
) {
    val categoryList = Category.entries.filter {
        it != Category.NOT_SELECTED
    }.toList()

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            //.clip(RoundedCornerShape(24.dp))
//            .background(
//                color = White100,
//            ),
    ) {
        itemsIndexed(
            items = categoryList,
        ) {index, category ->
           Card(
                modifier = Modifier.clip(RoundedCornerShape(16.dp)),
               colors = CardDefaults.cardColors(containerColor = White100)
            ) {
                Row(
                    modifier = Modifier
                        //.clip(RoundedCornerShape(16.dp))
                        .clickable {
                            onSelectCategoryClick(category)
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val colorPair = CategoryColorPairs[index % CategoryColorPairs.size]

                    if (category.icon != null) {
                        Box(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .size(42.dp)
                                .background(color = colorPair.background),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                modifier = Modifier,
                                imageVector = category.icon,
                                contentDescription = null,
                                tint = colorPair.icon
                            )
                        }
                    }
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        text = category.text,
                        maxLines = 1,
                        color = DarkUmber
                    )
                }
            }


            HorizontalDivider(
                color = Orange5,
                thickness = 4.dp
            )

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PostsScreenTopAppBar(
    scrollBehavior: TopAppBarScrollBehavior,
    value: String,
    onValueChange: (String) -> Unit,
    isQueryNotEmpty: Boolean,
    onClearQueryClick: () -> Unit
) {

    Column {
        TopAppBar(
            title = {
                Column() {
                    CustomOutlinedTextField(
                        modifier = Modifier.padding(end = 16.dp),
                        value = value,
                        label = {
                            Text("Поиск объявлений")
                        },
                        onValueChange = { query ->
                            onValueChange(query)
                        },
                        leadingIcon = {
                            Icon(
                                modifier = Modifier,
                                imageVector = ImageVector.vectorResource(R.drawable.ic_search),
                                contentDescription = null,
                                tint = Orange300
                            )
                        },
                        trailingIcon = {
                            if (isQueryNotEmpty) {
                                IconButton(
                                    onClick = onClearQueryClick

                                ) {
                                    Icon(
                                        modifier = Modifier.size(18.dp),
                                        imageVector = ImageVector.vectorResource(R.drawable.ic_clear),
                                        contentDescription = null,
                                        tint = Orange300
                                    )
                                }
                            }
                        },
                        horizontalDp = 0.dp
                    )
                }
            },
            actions = {
            },
            scrollBehavior = scrollBehavior,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Orange5,
                scrolledContainerColor = Orange5
            )
        )
    }
}

@Composable
private fun PostCard(
    modifier: Modifier = Modifier,
    onPostClick: () -> Unit,
    post: Post
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable {
                onPostClick()
            },
        elevation = CardDefaults.cardElevation(0.5.dp),
        colors = CardDefaults.cardColors(
            containerColor = White100
        ),
        shape = RoundedCornerShape(24.dp),
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .weight(3f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                ) {
                    val statusBackgroundColor =
                        if (post.status == Status.FOUND.text) Green100
                        else Red100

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

                    TextBoxWithStartIcon(
                        modifier = Modifier
                            .weight(1f),
                        text = post.createdAt.toShortDateString(),
                        colorText = Gray500,
                        colorBackground = Color.Transparent,
                        horizontalDp = 0.dp,
                        contentAlignment = Alignment.TopEnd
                    )
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = post.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp
                )

//                Spacer(Modifier.height(4.dp))

//                Text(
//                    text = post.description,
//                    style = MaterialTheme.typography.bodyMedium,
//                    maxLines = 2,
//                    overflow = TextOverflow.Ellipsis,
//                )

                Spacer(Modifier.height(8.dp))

                TextBoxWithStartIcon(
                    text = post.address,
                    colorText = Black100,
                    colorBackground = Color.Transparent,
                    horizontalDp = 0.dp,
                    icon = ImageVector.vectorResource(R.drawable.ic_location_pin),
                    tint = Black100,
                    maxLines = 2
                )

                Spacer(Modifier.height(8.dp))

                if (post.reward.isNotEmpty()) {
                    TextBoxWithStartIcon(
                        text = stringResource(R.string.reward, post.reward),
                        colorText = Orange300,
                        fontWeightText = FontWeight.Bold,
                        colorBackground = Orange5,
                        horizontalDp = 8.dp,
                        verticalDp = 4.dp,
                        icon = ImageVector.vectorResource(R.drawable.ic_money_bag),
                        tint = Orange300
                    )
                }
            }

            if (post.imageUrl != "") {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .size(90.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AsyncImage(
                            modifier = Modifier.fillMaxSize(),
                            model = post.imageUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            placeholder = painterResource(R.drawable.ic_image_50)
                        )
                    }
                }
            }
        }
    }
}