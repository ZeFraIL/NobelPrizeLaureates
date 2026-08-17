# Фильтрация лауреатов по номинациям

Добавлен экран для поиска лауреатов по категориям премий (номинациям).

## Изменения

### База данных
- В [DBHelper.java](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/java/zeev/fraiman/nobelprizelaureates/DBHelper.java) добавлены методы для получения списка уникальных номинаций и фильтрации лауреатов по ним.

### UI и Навигация
- Создан фрагмент [SearchByCategoryFragment](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/java/zeev/fraiman/nobelprizelaureates/ui/SearchByCategoryFragment.java).
- Добавлен пункт меню «Filter by Category» в [main_menu.xml](file:///C:/Users/zeevf/AndroidStudioProjects/NobelPrizeLaureates/app/src/main/res/menu/main_menu.xml).
- Новый фрагмент зарегистрирован в навигационном графе.

## Как проверить
1. В главном меню выберите «Filter by Category».
2. Выберите категорию (например, "Physics" или "Peace").
3. Убедитесь, что отображаются только лауреаты в этой номинации.
