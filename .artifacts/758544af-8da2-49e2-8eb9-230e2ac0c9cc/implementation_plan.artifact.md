# Реализация фильтрации лауреатов

Добавление возможности поиска лауреатов по имени через `SearchView` в Toolbar.

## Proposed Changes

### [UI]

#### [NEW] [main_menu.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/menu/main_menu.xml)
Создание файла меню с элементом поиска.

#### [MODIFY] [strings.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/values/strings.xml)
Добавление строки для подсказки в поиске (hint).

### [Logic]

#### [MODIFY] [LaureateAdapter.java](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/java/zeev/fraiman/nobelprizelaureates/ui/LaureateAdapter.java)
- Добавление копии полного списка лауреатов для фильтрации.
- Реализация метода `filter(String query)`, который будет обновлять отображаемый список.

#### [MODIFY] [LaureatesListFragment.java](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/java/zeev/fraiman/nobelprizelaureates/ui/LaureatesListFragment.java)
- Включение поддержки меню в фрагменте.
- Переопределение `onCreateOptionsMenu` для настройки `SearchView`.
- Обработка изменений текста в `SearchView` и вызов фильтрации в адаптере.

## Verification Plan

### Manual Verification
- Запустить приложение.
- Нажать на иконку поиска в Toolbar.
- Ввести имя известного лауреата (например, "Spence").
- Убедиться, что список фильтруется в реальном времени.
- Очистить поиск и убедиться, что отображается весь список.
