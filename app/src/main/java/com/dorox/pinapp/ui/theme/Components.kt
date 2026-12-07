package com.dorox.pinapp.ui.theme

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults.filterChipBorder
import androidx.compose.material3.FilterChipDefaults.filterChipColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.dorox.pinapp.R
import com.dorox.pinapp.domain.entity.Category
import com.dorox.pinapp.domain.entity.Status
import kotlin.collections.forEach


@Composable
fun CustomTextButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    enabled: Boolean = true,
    containerColor: Color = Orange300,
    contentColor: Color = White100,
    content: @Composable (RowScope.() -> Unit)
) {
    TextButton(
        modifier = modifier
            .height(56.dp),
        shape = RoundedCornerShape(24.dp),
        onClick = {
            onClick()
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContentColor = Gray500,
            disabledContainerColor = Orange5
        ),
        enabled = enabled,
        content = content
    )
}

@Composable
fun TextBoxWithStartIcon(
    modifier: Modifier = Modifier,
    text: String,
    colorText: Color,
    colorBackground: Color,
    fontWeightText: FontWeight? = null,
    contentAlignment: Alignment = Alignment.TopStart,
    horizontalDp: Dp = 0.dp,
    verticalDp: Dp = 0.dp,
    icon: ImageVector? = null,
    tint: Color? = null,
    maxLines: Int = 1
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(color = colorBackground)
            .padding(horizontal = horizontalDp, vertical = verticalDp),
        contentAlignment = contentAlignment
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null && tint != null) {
                Icon(
                    modifier = Modifier
                        .size(20.dp),
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint
                )
                Spacer(Modifier.width(2.dp))
            }
            Text(
                text = text,
                color = colorText,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = maxLines,
                overflow = TextOverflow.Ellipsis,
                fontWeight = fontWeightText
            )
        }

    }
}

@Composable
fun TextBoxWithStartAndEndIcons(
    modifier: Modifier = Modifier,
    startIcon: ImageVector,
    startIconColor: Color,
    startIconSize: Dp = 24.dp,
    startIconBackgroundColor: Color = Color.Transparent,
    titleText: String = "",
    titleColor: Color = Black100,
    descriptionText: String,
    descriptionColor: Color = Black100,
    endIcon: ImageVector? = null,
    endIconColor: Color = Color.Unspecified,
    endIconSize: Dp = 24.dp,
    onEndIconClick: (() -> Unit)? = null,
    isEndIconClickEnabled: Boolean = false,
    horizontalDp: Dp = 16.dp,
    verticalDp: Dp = 16.dp
    ) {
    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = horizontalDp, vertical = verticalDp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .size(40.dp)
                    .background(color = startIconBackgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    modifier = Modifier

                        .size(startIconSize),
                    imageVector = startIcon,
                    contentDescription = null,
                    tint = startIconColor
                )
            }

            Spacer(Modifier.width(16.dp))

            Column(
                modifier = Modifier.fillMaxWidth().weight(1f),
                //horizontalAlignment = Alignment.Start
            ) {
                if (titleText.isNotEmpty()) {
                    Text(
                        text = titleText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = titleColor,
                    )
                    Spacer(Modifier.height(4.dp))
                }
                SelectionContainer {
                    Text(
                        text = descriptionText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = descriptionColor
                    )
                }
            }
            if (endIcon != null && onEndIconClick != null) {

                    IconButton(
                        onClick = {
                            onEndIconClick()
                        },
                        enabled = isEndIconClickEnabled
                    ) {
                        Icon(
                            modifier = Modifier
                                .size(endIconSize),
                            imageVector = endIcon,
                            contentDescription = null,
                            tint = endIconColor,
                        )
                    }
            } else if (endIcon != null) {
                Icon(
                    modifier = Modifier
                        .size(endIconSize),
                    imageVector = endIcon,
                    contentDescription = null,
                    tint = endIconColor,
                )
            }
        }
    }
}

@Composable
fun SelectStatusSegmentedButtons(
    modifier: Modifier = Modifier,
    onSelectStatusClick: (Status) -> Unit,
    selectedButtonStatus: Status
) {
    //var selectedStatus by remember { mutableStateOf(Status.NOT_SELECTED) }
    val statuses = Status.entries.filter { it != Status.NOT_SELECTED }.toList()

    SingleChoiceSegmentedButtonRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        space = (-8).dp
    ) {
        statuses.forEach { status ->
            SegmentedButton(
                modifier = modifier
                    .height(56.dp),
                shape = RoundedCornerShape(24.dp),
                onClick = {
                    onSelectStatusClick(status)
                },
                selected = status == selectedButtonStatus,
                label = {
                    Text(
                        text = status.text,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                    )
                },
                icon = {
                    SegmentedButtonDefaults.Icon(
                        active = false,
                    )
                },
                border = SegmentedButtonDefaults.borderStroke(
                    width = 0.dp,
                    color = if (selectedButtonStatus == status)
                        Orange300
                    else
                        White100,
                ),

                colors = SegmentedButtonDefaults.colors(
                    activeContentColor = White100,
                    activeContainerColor = Orange300,
                    inactiveContainerColor = White100,
                    inactiveContentColor = Gray500,

                )
            )
        }
    }
}

@Composable
fun SelectCategoryFilterChips(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    onSelectCategoryClick: (Category) -> Unit,
    categories: List<Category>,
    selectedChipCategory: Category
) {

    LazyRow(
        modifier = modifier
            .fillMaxWidth(),
            //.background(color = Color.Transparent),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
        contentPadding = contentPadding
    ) {
        categories.forEach { category ->
            item {
                FilterChip(
                    selected = selectedChipCategory == category,
                    onClick = {
                        onSelectCategoryClick(category)
                    },
                    label = {
                        Text(
                            modifier = Modifier
                                .padding(top = 8.dp, bottom = 8.dp, start = 0.dp, end = 0.dp),
                            text = category.text,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    leadingIcon = {
                        if (category.icon != null) {
                            Icon(
                                modifier = Modifier
                                    .size(20.dp),
                                    //.padding(start = 4.dp),
                                imageVector = category.icon,
                                contentDescription = null
                            )
                        }
                    },
                    shape = RoundedCornerShape(24.dp),
                    colors = filterChipColors(
                        containerColor = White100,
                        selectedContainerColor = Orange300,
                        iconColor = Gray550,
                        selectedLeadingIconColor = White100,
                        selectedLabelColor = White100,
                        labelColor = Gray500
                    ),
                    border = filterChipBorder(
                        enabled = true,
                        selected = selectedChipCategory == category,
                        selectedBorderColor = Orange300,
                        borderColor = White100,
                        selectedBorderWidth = 0.dp,
                    )
                )
            }
        }
    }
}

@Composable
fun CustomOutlinedTextField(
    modifier: Modifier = Modifier,
    value: String,
    label: @Composable (() -> Unit)? = null,
    placeholderText: String = "",
    onValueChange: (String) -> Unit,
    trailingIcon: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Unspecified,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    horizontalDp: Dp = 16.dp,

) {

   // val focusManager = LocalFocusManager
    OutlinedTextField(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalDp),
        value = value,
        label = label,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholderText,
                style = MaterialTheme.typography.bodyLarge,
            )
        },
        visualTransformation = visualTransformation,
        trailingIcon = trailingIcon,
        leadingIcon = leadingIcon,
        shape = RoundedCornerShape(24.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Orange300,
            unfocusedBorderColor = White100,
            focusedContainerColor = White100,
            unfocusedContainerColor = White100,
            unfocusedPlaceholderColor = Gray500,
            focusedPlaceholderColor = Gray500,
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        textStyle = TextStyle(fontSize = 16.sp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomScreenTopAppBar(
    onBackIconClick: () -> Unit,
    title: String
) {
    TopAppBar(
        modifier = Modifier.shadow(4.dp),
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
        },
        navigationIcon = {
            Box(
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = onBackIconClick

                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_back),
                        contentDescription = null
                    )
                }
            }

        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Orange5,
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAlertDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    title: String,
    onConfirmClick: () -> Unit,
    onCancelClick: () -> Unit
) {

    BasicAlertDialog(
        onDismissRequest = onDismissRequest
    ) {
        Surface(
            modifier = modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(24.dp),
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(modifier = Modifier.padding(24.dp)) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = onCancelClick

                    ) {
                        Text(text = stringResource(R.string.no))
                    }

                    TextButton(
                        onClick = onConfirmClick
                    ) {
                        Text(text = stringResource(R.string.yes))
                    }
                }

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomErrorDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    title: String = "",
    text: String = "",
    showRefreshButton: Boolean = false,
    onRefreshButtonClick: (() -> Unit)? = null
) {

    BasicAlertDialog(
    onDismissRequest = onDismissRequest,
    content = {
        Surface(
            shape = RoundedCornerShape(24.dp),
            tonalElevation = 6.dp,
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium
                )
                if (showRefreshButton) {
                    CustomTextButton(
                        modifier.height(48.dp),
                        onClick = { onRefreshButtonClick?.invoke() }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_refresh),
                            contentDescription = null,
                            tint = White100
                        )
                        Text(
                            text = "Обновить"
                        )
                    }
                }
            }
        }
    }
    )
}

@Composable
fun ErrorButton(
    errorText: String,
    onRefreshButtonClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text(text = errorText)

            Spacer(Modifier.height(8.dp))

            CustomTextButton(
                modifier = Modifier.padding(horizontal = 50.dp),
                onClick = {
                    onRefreshButtonClick()
                }
            ) {
                Text(
                    text = "Повторить"
                )
            }
        }

    }
}

@Composable
fun LoadingIndicator() {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ShowImageBox(
    modifier: Modifier = Modifier,
    imageUrl: String,
    onDeleteImageClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(max = 400.dp)
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(color = White100)
    ) {
        AsyncImage(
            modifier = Modifier
                .fillMaxWidth(),
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Fit
        )
        Box(
            modifier = Modifier
                .padding(8.dp)
                .size(32.dp)
                .align(Alignment.TopEnd)
                .background(color = Gray150, shape = CircleShape)
                .clip(CircleShape)
                .clickable { onDeleteImageClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                modifier = Modifier
                    .size(20.dp),
                imageVector = ImageVector.vectorResource(R.drawable.ic_clear),
                contentDescription = null,
                tint = Gray550
            )
        }
    }
}

@Composable
fun AddImageBox(
    modifier: Modifier = Modifier,
    onAddImageClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(color = White100),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(16.dp))

            Icon(
                modifier = Modifier.size(60.dp),
                imageVector = ImageVector.vectorResource(R.drawable.ic_add_image),
                tint = Orange300,
                contentDescription = null
            )

            Spacer(Modifier.height(8.dp))

            CustomTextButton(
                modifier = Modifier.height(42.dp).width(160.dp),
                onClick = {onAddImageClick()}
            ) {
                Text(
                    text = "Добавить фото",
                    color = White100,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "JPG, PNG до 10 МБ",
                color = Gray500,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
fun LabelText(
    modifier: Modifier = Modifier,
    text: String
) {
    Text(
        modifier = modifier.padding(horizontal = 16.dp),
        text = text,
        style = MaterialTheme.typography.titleMedium
    )
}

@Composable
fun BottomAppBarWithButton(
    onButtonClick: () -> Unit,
    enabled: Boolean,
    isLoading: Boolean,
) {

    BottomAppBar(
        modifier = Modifier
            .shadow(4.dp)
            .animateContentSize(),
        containerColor = White100
    ) {
        CustomTextButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            onClick = onButtonClick,
            enabled = enabled && !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp))
            } else {
                Text(
                    text = "Опубликовать",
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 18.sp
                )
            }
        }

    }
}