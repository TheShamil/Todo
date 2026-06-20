package com.example.todoapp.presentation.main.composable

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.TextStyle
import com.example.todoapp.util.modifier.clearFocusOnKeyboardDismiss

// Поле ввода, на которое автоматически устанавливается фокус при его первой композиции (при его
// создании).
@Composable
fun AutoFocusedTextField(
    value: String,
    onValueChange: (value: String) -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = LocalTextStyle.current,
    singleLine: Boolean = false
) {
    val focusRequester = remember { FocusRequester() }
    // "Создается ли поле ввода впервые". Нужна эта переменная для того, чтобы установить фокус
    // полю при первом его создании, но не устанавливать ему фокус при дальнейших рекомпозициях
    // (в особенности, при пересозданиях activity, потому что мы не знаем, был ли у поля ввода фокус
    // до пересоздания activity, т. к. пользователь мог его благополучно убрать, тогда зачем нам
    // возвращать фокус полю после пересоздания activity, если пользователь его отменил?).
    // Возможности восстанавливать фокус после пересоздания activity я не нашел (т. е. чтобы фокус
    // возвращался полю, если у этого поля был фокус прямо перед пересозданием экрана).
    var isCreated by rememberSaveable { mutableStateOf(true) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .focusRequester(focusRequester = focusRequester)
            .clearFocusOnKeyboardDismiss()
            .then(other = modifier),
        textStyle = textStyle,
        singleLine = singleLine
    )

    // При первом создании поля ввода фокус установится. Далее isCreated поменяется и мы уже не
    // сможем зайти в LaunchedEffect при дальнейших рекомпозициях поля. LE нужен, потому что его
    // требует функция requestFocus() объекта focusRequester.
    if (isCreated) LaunchedEffect(key1 = Unit) {
        focusRequester.requestFocus()
        isCreated = false
    }
}