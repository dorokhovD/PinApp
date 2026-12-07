package com.dorox.pinapp.domain.entity

import androidx.compose.ui.graphics.vector.ImageVector
import com.dorox.pinapp.ui.icons.ic_accessories
import com.dorox.pinapp.ui.icons.ic_bags
import com.dorox.pinapp.ui.icons.ic_clothes
import com.dorox.pinapp.ui.icons.ic_devices
import com.dorox.pinapp.ui.icons.ic_documents
import com.dorox.pinapp.ui.icons.ic_keys
import com.dorox.pinapp.ui.icons.ic_kids
import com.dorox.pinapp.ui.icons.ic_pets
import com.dorox.pinapp.ui.icons.ic_sports
import com.dorox.pinapp.ui.icons.ic_transport
import com.dorox.pinapp.ui.icons.ic_wallet


enum class Category(val text: String, val icon: ImageVector? = null) {
    NOT_SELECTED(""),
    ACCESSORIES("Аксессуары", ic_accessories),

    KIDS("Детские вещи", ic_kids),
    DOCUMENTS("Документы", ic_documents),
    PETS("Животные", ic_pets),
    WALLET("Кошелёк", ic_wallet),
    KEYS("Ключи", ic_keys),
    CLOTHING("Одежда", ic_clothes),
    SPORTS("Спортивные вещи", ic_sports),
    BAGS("Сумки", ic_bags),
    TRANSPORT("Транспортные вещи", ic_transport),
    ELECTRONICS("Электроника", ic_devices),






}