

package com.dorox.pinapp.presentation.screen.creation

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.dorox.pinapp.R
import com.dorox.pinapp.domain.entity.Category
import com.dorox.pinapp.domain.entity.Status
import com.dorox.pinapp.ui.theme.AddImageBox
import com.dorox.pinapp.ui.theme.BottomAppBarWithButton
import com.dorox.pinapp.ui.theme.CustomOutlinedTextField
import com.dorox.pinapp.ui.theme.CustomScreenTopAppBar
import com.dorox.pinapp.ui.theme.LabelText
import com.dorox.pinapp.ui.theme.Orange300
import com.dorox.pinapp.ui.theme.Orange5
import com.dorox.pinapp.ui.theme.SelectCategoryFilterChips
import com.dorox.pinapp.ui.theme.SelectStatusSegmentedButtons
import com.dorox.pinapp.ui.theme.ShowImageBox
import com.dorox.pinapp.ui.theme.White100

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePostScreen(
    viewModel: CreatePostViewModel = hiltViewModel(),
    onFinished: () -> Unit,

) {
    val state = viewModel.state.collectAsState()

    val suggestionsState by viewModel.suggestionsState.collectAsState()

    val categories = Category.entries.filter {
        it != Category.NOT_SELECTED
    }.toList()

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri ->
            uri?.let {
                viewModel.processCommand(CreatePostCommand.AddImage(uri = it))
            }
        }
    )

    //val selectedChipCategory by remember { mutableStateOf(Category.NOT_SELECTED) }

    //val selectedButtonStatus by remember { mutableStateOf(Status.NOT_SELECTED) }

    when (val currentState = state.value) {
        is CreatePostState.Creation -> {

            val selectedChipCategory = Category.entries.first { it.text == currentState.category.text}

            val selectedButtonStatus = Status.entries.first {it.text == currentState.status.text }

            Scaffold(
                topBar = {
                    CustomScreenTopAppBar(
                        title = "Новое объявление",
                        onBackIconClick = {
                            onFinished()
                        }
                    )
                },
                bottomBar = {
                    BottomAppBarWithButton(
                        onButtonClick = {
                            viewModel.processCommand(CreatePostCommand.Save)
                        },
                        enabled = currentState.isSaveEnable,
                        isLoading = currentState.isLoading
                    )
                }
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .background(color = Orange5)
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState())
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    LabelText(text = "Статус *")

                    Spacer(modifier = Modifier.height(8.dp))

                    SelectStatusSegmentedButtons(
                        onSelectStatusClick = {
                            viewModel.processCommand(command = CreatePostCommand.SelectStatus(it))
                        },
                        selectedButtonStatus = selectedButtonStatus,
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    LabelText(text = "Категория *")

                    SelectCategoryFilterChips(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        onSelectCategoryClick = {
                            viewModel.processCommand(command = CreatePostCommand.SelectCategory(it))
                        },
                        categories = categories,
                        selectedChipCategory = selectedChipCategory
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    LabelText(text = "Адрес *")

                    Spacer(modifier = Modifier.height(8.dp))

                    ExposedDropdownMenuBox(
                        expanded = suggestionsState.isNotEmpty(),
                        onExpandedChange = { },
                    ) {
                        CustomOutlinedTextField(
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable),
                            value = currentState.address,
                            placeholderText = "Город, улица, метро",
                            onValueChange = {
                                viewModel.processCommand(CreatePostCommand.InputAddress(it))
                            },

                            trailingIcon = {
                                Row(
                                    horizontalArrangement = Arrangement.End,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    //ExposedDropdownMenuDefaults.TrailingIcon(expanded = suggestionsState.isNotEmpty())
                                    if (currentState.address.isNotEmpty()) {
                                        IconButton(
                                            onClick = {
                                                viewModel.processCommand(CreatePostCommand.ClearAddress)
                                            }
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
                        )

                        ExposedDropdownMenu(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            expanded = suggestionsState.isNotEmpty(),
                            onDismissRequest = {},
                            containerColor = White100,
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            suggestionsState.forEach { suggestion ->
                                DropdownMenuItem(
                                    text = {
                                        Text(text = suggestion.value)
                                    },
                                    onClick = {
                                        viewModel.processCommand(CreatePostCommand.SelectAddress(address = suggestion.value))
                                    }
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    LabelText(text = "Заголовок *")

                    Spacer(modifier = Modifier.height(8.dp))

                    CustomOutlinedTextField(
                        value = currentState.title,
                        placeholderText = "Введите заголовок объявления",
                        onValueChange = {
                            viewModel.processCommand(CreatePostCommand.InputTitle(it))
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    LabelText(text = "Описание")

                    Spacer(modifier = Modifier.height(8.dp))

                    CustomOutlinedTextField(
                        modifier = Modifier
                            .heightIn(min = 120.dp),
                        value = currentState.description,
                        placeholderText = "Особые приметы, размер, цвет",
                        onValueChange = {
                            viewModel.processCommand(CreatePostCommand.InputDescription(it))
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LabelText(text = "Контакт *")

                    Spacer(modifier = Modifier.height(8.dp))

                    CustomOutlinedTextField(
                        value = currentState.contact,
                        placeholderText = "Как с вами связаться?",
                        onValueChange = {
                            viewModel.processCommand(CreatePostCommand.InputContact(it))
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    LabelText(text = "Фото")

                    Spacer(modifier = Modifier.height(8.dp))

                    if (currentState.imageUrl == "") {
                        AddImageBox(
                            onAddImageClick = {
                                imagePicker.launch("image/*")

                            }
                        )
                    } else {
                        ShowImageBox(
                            imageUrl = currentState.imageUrl,
                            onDeleteImageClick = {
                                viewModel.processCommand(CreatePostCommand.DeleteImage)
                            }
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    if (currentState.status == Status.LOST) {

                        LabelText(text = "Вознаграждение")

                        Spacer(modifier = Modifier.height(8.dp))

                        CustomOutlinedTextField(
                            value = currentState.reward,
                            placeholderText = "Например: 1000 Р (необязательно)",
                            keyboardType = KeyboardType.Phone,
                            onValueChange = {
                                viewModel.processCommand(CreatePostCommand.InputReward(it))
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                }
            }

        }
        CreatePostState.Finished -> {
            onFinished()
        }
    }
}




