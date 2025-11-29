# תיעוד פרויקט "ChooseFromMany"

מסמך זה מתאר את הקבצים (קבצי java) המרכזיים ואת מטרתם בפרויקט. הפרויקט מדגים דרכים שונות להציג רשימות ולהשתמש ברכיבי ניווט באנדרואיד.

---

## 1. מודל הנתונים

### `Book.java`

*   **מטרה:** זהו קובץ פשוט לאחסון נתונים, המכונה לעתים קרובות POJO (Plain Old Java Object) או מודל. הוא אינו מכיל לוגיקה מורכבת; מטרתו היחידה היא להחזיק מידע על ספר בודד.
*   **נקודות מפתח:**
    *   יש לו שלושה שדות פרטיים: `title` (כותרת), `author` (מחבר) ו-`language` (שפה).
    *   הבנאי (constructor) `Book(String title, String author, String language)` מאפשר ליצור אובייקטים חדשים של ספרים עם נתונים ראשוניים.
    *   מתודות `get...` (getters) מאפשרות לקבל נתונים מהאובייקט, ומתודות `set...` (setters) מאפשרות לשנות אותם.

---

## 2. מסכים (Activities)

### `MainActivity.java`

*   **מטרה:** המסך הראשי של היישום. הוא משמש כתפריט ראשי למעבר לחלקים אחרים ומתמחים יותר בפרויקט.
*   **נקודות מפתח:**
    *   מכיל מספר כפתורים (`Button`) עבור כל חלק رئيسي בפרויקט.
    *   מממש את הממשק `View.OnClickListener` לטיפול מרכזי בכל הלחיצות במתודה אחת `onClick`.
    *   במתודה `onClick`, באמצעות מבנה `if-else if`, המערכת מזהה איזה כפתור נלחץ ויוצרת `Intent` מתאים להפעלת `Activity` חדש.

### `ListViewSection.java`, `RecyclerViewSection.java`, `ChooseComponentsSection.java`

*   **מטרה:** אלו הם מסכי-מ容器 (container activities). לכולם יש מבנה זהה: בצד שמאל – רשימת כפתורים נגללת, ובצד ימין – אזור (`FrameLayout`) להצגת התוכן.
*   **נקודות מפתח:**
    *   הם מדגימים תבנית עיצוב פופולרית של **Master-Detail**, שבה מסך אחד מכיל גם רשימה לבחירה וגם אזור להצגת פרטים.
    *   בלחיצה על כפתור בצד שמאל, הם טוענים לתוך ה-`FrameLayout` את ה**פרגמנט** (`Fragment`) המתאים, שמכיל את המימוש הספציפי (למשל, רשימה עם סמלים או עם תיבות סימון).

### `NavigationSection.java`

*   **מטרה:** מדגים שימוש ב-`Navigation Drawer` (תפריט ניווט צדדי נשלף).
*   **נקודות מפתח:**
    *   ה-layout של המסך (`activity_navigation_section.xml`) מבוסס על `DrawerLayout`.
    *   משתמש ב-`Toolbar` בתור `ActionBar` להצגת סמל ה"המבורגר" (שלושה קווים).
    *   `ActionBarDrawerToggle` מקשר בין ה-`Toolbar` ל-`DrawerLayout`, ומספק את האנימציה וטיפול בפתיחה/סגירה של התפריט.
    *   ה-Activity מממש את `NavigationView.OnNavigationItemSelectedListener` כדי לטפל בלחיצות על פריטים בתפריט הצדדי ולטעון את הפרגמנט המתאים ל-`FrameLayout`.

### `SideNavigationBar.java`

*   **מטרה:** מדגים שימוש ב-`NavigationRailView` (סרגל ניווט צדדי מ-Material Design 3), שמתאים במיוחד לטאבלטים ולמצב 가로 (landscape).
*   **נקודות מפתח:**
    *   ה-layout של המסך מכיל `NavigationRailView` בצד שמאל ו-`FrameLayout` לתוכן בצד ימין.
    *   מטפל בלחיצות על הסמלים בסרגל, וטוען ל-`FrameLayout` פרגמנט עם רשימת ספרים בשפה שנבחרה.
    *   מטפל גם בלחיצה על כפתור ה"חזרה" שנמצא ב"כותרת" (`headerLayout`) של הסרגל.

### `ViewPagerActivity.java`

*   **מטרה:** מדגים שימוש ב-`ViewPager2` וב-`TabLayout` ליצירת לשוניות (tabs) שניתן להחליק ביניהן (swipe).
*   **נקודות מפתח:**
    *   משתמש ב-`TabLayoutMediator` כדי לקשר בין ה-`TabLayout` ל-`ViewPager2`.
    *   `LanguagePagerAdapter` (מתאם מותאם אישית) מספק את הפרגמנט הנכון עבור כל לשונית.

### `WheelPickerSection.java` & `ListWithPickersActivity.java`

*   **מטרה:** מדגימים שימוש ב-`NumberPicker` (גלגל בחירה).
*   `WheelPickerSection`: משתמש ב-`NumberPicker` בודד כרכיב التحكم הראשי לסינון רשימה.
*   `ListWithPickersActivity`: מראה כיצד להשתמש ב-`NumberPicker` **בתוך** כל פריט ב-`ListView`, וכיצד לשמור על הערך שלו בזמן גלילה.

### `CircularListActivity.java`

*   **מטרה:** מדגים יצירת `View` מותאם אישית באופן מלא באמצעות `Canvas` (משטח ציור).
*   **נקודות מפתח:**
    *   אינו משתמש ברכיבים סטנדרטיים כמו `ListView` או `RecyclerView`.
    *   כל לוגיקת הציור וטיפול במחוות המשתמש נמצאת בקובץ `CircularListView`.

---

## 3. View מותאם אישית

### `CircularListView.java`

*   **מטרה:** `View` מותאם אישית שמצייר רשימת כותרות ספרים במעגל ומאפשר לסובב אותה.
*   **נקודות מפתח:**
    *   `onDraw(Canvas canvas)`: המתודה הראשית שבה כל ה"קסם" קורה. היא מחשבת את הקואורדינטות של כל פריט על גבי המעגל ומציירת את הטקסט באמצעות `canvas.drawText()`.
    *   `onTouchEvent(MotionEvent event)`: מטפלת במחוות המשתמש. היא מבחינה בין לחיצה קצרה (tap) לגרירה (swipe), ומאפשרת גם לסובב את הגלגל וגם ללחוץ על פריטים.
    *   **ממשק `OnItemClickListener`**: מאפשר ל-`View` "להודיע" ל-Activity שלחצו על פריט, ובכך מפריד בין לוגיקת הציור ללוגיקת הטיפול בלחיצות.

---

## 4. פרגמנטים (Fragments) והמתאמים (Adapters) שלהם

אלו הם הפרגמנטים והמתאמים שנטענים לתוך ה-`FrameLayout` במסכי-הcontainer שלנו.

### עבור `ListView`:

*   `SimpleListFragment`: רשימה פשוטה עם `ArrayAdapter` סטנדרטי.
*   `IconListFragment` ו-`IconAuthorAdapter`: רשימה עם סמל וטקסט, דורשת מתאם מותאם אישית כדי לקשר נתונים לשני `TextView`.
*   `ChecklistFragment`: רשימה עם תיבות סימון, משתמשת ב-`ListView` במצב `CHOICE_MODE_MULTIPLE`.
*   `CustomListFragment` ו-`CustomBookAdapter`: רשימה עם עיצוב מותאם אישית באופן מלא לכל פריט.
*   `LiveSearchFragment`: מדגים סינון רשימה בזמן אמת באמצעות `EditText` ו-`TextWatcher`.
*   `ContextMenuFragment`: מראה כיצד ליצור תפריט הקשר (בלחיצה ארוכה) עבור פריטי `ListView`.
*   `ListWithButtonsFragment` ו-`BookWithButtonsAdapter`: רשימה שבה כל פריט מכיל כפתורים לחיצים.
*   `ExpandableListFragment` ו-`ExpandableBookAdapter`: רשימה "מתרחבת" שבה לחיצה על פריט חושפת מידע נוסף.
*   `DragDropListFragment` ו-`DragDropAdapter`: מדגים פונקציונליות של גרירה ושחרור (Drag & Drop) לשינוי סדר הפריטים.

### עבור `RecyclerView`:

*   `RecyclerViewFragment` ו-`BookRecyclerAdapter`: הדגמה של `RecyclerView` עם `LinearLayoutManager` (גלילה אנכית/אופקית).
*   `GridRecyclerViewFragment` ו-`BookGridAdapter`: הדגמה של `GridLayoutManager` (רשת) ו-`SpanSizeLookup` (איחוד תאים).
*   `StaggeredGridFragment` ו-`BookStaggeredGridAdapter`: הדגמה של `StaggeredGridLayoutManager` (רשת א-סימטרית, בדומה ל-Pinterest).
*   `AnimatorFragment`: מראה כיצד אנימציות `DefaultItemAnimator` פועלות בעת הוספה/הסרה של פריטים.
*   `SwipeDismissFragment`: מדגים הסרת פריט באמצעות החלקה (swipe) בעזרת `ItemTouchHelper`.

### עבור `ChooseComponentsSection` ו-`NavigationSection`:

*   `SpinnerCardFragment`, `AutocompleteFragment`, `LanguageFilterFragment`, `ToggleGroupFragment`, `ChipFilterFragment`, `RadioFilterFragment`: כל אחד מהפרגמנטים הללו מדגים עבודה של רכיב Material-Component ספציפי בשילוב עם רשימה או כרטיס.
*   `ToggleableFieldsAdapter`: מתאם מיוחד שיודע לשנות בזמן אמת את נראות השדות ב-`RecyclerView`.
*   `BottomNavigationFragment`: פרגמנט-container שמנהל בעצמו `BottomNavigationView` ומחליף בין פרגמנטים-ילדים.
*   `BookListFragment` ו-`SimpleBookListFragment`: פרגמנטים אוניברסליים להצגת רשימות, הנמצאים בשימוש חוזר בחלקים שונים של היישום.
