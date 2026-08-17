# Фильтрация лауреатов по номинациям

Реализация нового экрана для поиска лауреатов по категориям премий (Physics, Chemistry, Peace, Medicine, Literature, Economic Sciences).

## Proposed Changes

### [Database]
#### [MODIFY] [DBHelper.java](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/java/zeev/fraiman/nobelprizelaureates/DBHelper.java)
- Добавление метода `getUniqueCategories()`, возвращающего список всех уникальных категорий из таблицы `prizes`.
- Добавление метода `getLaureatesByCategory(String category)`, выполняющего JOIN таблиц для поиска лауреатов в конкретной номинации.

### [UI]
#### [NEW] [fragment_search_by_category.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/layout/fragment_search_by_category.xml)
Создание разметки с выпадающим списком для выбора номинации и `RecyclerView` для результатов.

#### [MODIFY] [nav_graph.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/navigation/nav_graph.xml)
Регистрация нового фрагмента и создание перехода.

#### [MODIFY] [main_menu.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/menu/main_menu.xml)
Добавление пункта «Filter by Category».

#### [MODIFY] [strings.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/values/strings.xml)
Добавление необходимых строковых ресурсов.

### [Logic]
#### [NEW] [SearchByCategoryFragment.java](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/java/zeev/fraiman/nobelprizelaureates/ui/SearchByCategoryFragment.java)
Реализация логики выбора категории и отображения лауреатов.

## Verification Plan

### Manual Verification
- Открыть приложение.
- Перейти в меню «Filter by Category».
- Выбрать номинацию (например, "Peace").
- Убедиться, что список отображает всех лауреатов данной категории.
