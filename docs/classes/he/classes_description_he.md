<div dir="rtl">

# תיאור מחלקות של אפליקציית Android (Java)
> שפה: עברית | רמה: תלמידי תיכון

---

# 1. `ListWithPickersActivity`

## 1. מידע כללי

- **שם המחלקה:** `ListWithPickersActivity`
- **סוג:** Activity (מסך באפליקציה)
- **מטרה:** מציגה רשימת ספרים עם אלמנטים של בחירה (pickers). טוענת נתוני ספרים מקובץ XML ומעבירה אותם למתאם (adapter) מותאם אישית.
- **אינטראקציה:** משתמשת ב-`BookWithPickerAdapter` להצגת נתונים ב-`ListView`. קוראת נתונים מקובץ XML משאב `res/xml/books.xml`.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `books` | `ArrayList<Book>` | רשימת כל הספרים שנטענו מה-XML | `loadBooksFromXml()`, מועבר למתאם |

---

## 3. מתודות המחלקה

### מתודה: `onCreate`
- **סוג:** `protected`
- **ערך מוחזר:** `void` (לא מחזיר כלום)
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `savedInstanceState` | `Bundle` | המצב השמור של ה-Activity (יכול להיות null) |

- **מה עושה:**
  1. קורא ל-`super.onCreate()` — צעד חובה לאתחול תקין של Activity.
  2. מגדיר את ה-layout (`activity_list_with_pickers.xml`) באמצעות `setContentView`.
  3. קורא ל-`loadBooksFromXml()` לטעינת הספרים.
  4. מאתר את ה-`ListView` לפי ID (`lvWithPickers`).
  5. יוצר `BookWithPickerAdapter` ומחבר אותו לרשימה.
- **מתי נקרא:** אוטומטית בעת יצירת (פתיחת) המסך.

---

### מתודה: `loadBooksFromXml`
- **סוג:** `private`
- **ערך מוחזר:** `void`
- **פרמטרים:** אין

- **מה עושה:**
  1. פותח את קובץ XML ‏`R.xml.books` דרך `XmlResourceParser` — אובייקט מיוחד לקריאת קובצי XML ב-Android.
  2. בלולאה קורא את ה-XML אירוע אחר אירוע: מחפש תגיות `<book>`.
  3. עבור כל תגית `<book>` מחלץ תכונות: `title`, `author`, `language`.
  4. יוצר אובייקט `Book` ומוסיף לרשימת `books`.
  5. בבלוק `finally` סוגר את ה-parser לשחרור משאבים.
- **מתי נקרא:** מתוך `onCreate`, ידנית.
- **מה חשוב להבין:**
  - `XmlPullParser` הוא parser "מושך": קורא XML ברצף, אירוע אחר אירוע.
  - בלוק `try-catch` מטפל בשגיאות קריאת קובץ אפשריות.
  - ⚠️ **בעיה פוטנציאלית:** `e.printStackTrace()` הוא שיטה גרועה לקוד ייצור. עדיף להשתמש ב-`Log.e(TAG, "שגיאה", e)`.

---

## 4. מחזור חיים

| מתודה | מתי נקראת | מה קורה במחלקה |
|-------|-----------|----------------|
| `onCreate` | בעת יצירת ה-Activity | טעינת XML, הגדרת ListView |

---

## 5. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `ListView` | `lvWithPickers` | מציג את רשימת הספרים עם pickers |

- חיבור דרך `findViewById`.
- אירועים: מטופלים בתוך `BookWithPickerAdapter`.

---

## 6. אינטראקציה עם רכיבים אחרים

- **`BookWithPickerAdapter`** — מתאם שהופך את נתוני הרשימה `books` לשורות רשימה עם אלמנטי בחירה.
- **`Book`** — מודל נתונים (מחלקת מיכל לאחסון מידע על ספר).
- **`R.xml.books`** — משאב XML עם נתוני הספרים.

---

## 7. לוגיקה כללית של המחלקה

1. המסך נפתח.
2. ספרים נטענים מה-XML.
3. הרשימה מועברת למתאם.
4. המתאם מציג ספרים ב-ListView.

---

## 8. הסבר פשוט

> דמיינו קטלוג ספרייה על נייר (קובץ XML). ה-Activity הזה הוא הספרן שלוקח את הקטלוג, קורא אותו ומניח את כל הספרים על המדף (ListView) כך שניתן לצפות בכל אחד בנוחות.

---
---

# 2. `DrawerPlaceholderFragment`

## 1. מידע כללי

- **שם המחלקה:** `DrawerPlaceholderFragment`
- **סוג:** Fragment (חלק ממסך)
- **מטרה:** Fragment פשוט כ"מציין מקום" (placeholder) עבור לוח ניווט צדדי (Navigation Drawer). מציג הודעת טקסט שמועברת בעת היצירה.
- **אינטראקציה:** משמש כתוכן של מסגרת בעת פתיחת פריטי תפריט הניווט.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `ARG_TEXT` | `String` (קבוע) | מפתח להעברת טקסט דרך Bundle | `newInstance()`, `onCreateView()` |

---

## 3. מתודות המחלקה

### מתודה: `newInstance` (מתודת factory סטטית)
- **סוג:** `public static`
- **ערך מוחזר:** `DrawerPlaceholderFragment`
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `text` | `String` | טקסט להצגה ב-Fragment |

- **מה עושה:**
  1. יוצר מופע חדש של ה-Fragment.
  2. אורז את `text` ב-`Bundle` (מיכל נתונים) עם מפתח `ARG_TEXT`.
  3. מחבר את ה-Bundle ל-Fragment דרך `setArguments`.
  4. מחזיר את ה-Fragment המוכן.
- **מתי נקרא:** מה-Activity בעת יצירת ה-Fragment.
- **מה חשוב:** זהו תבנית Android סטנדרטית — נתונים מועברים דרך `Bundle`, לא דרך ה-constructor. זה הכרחי כי Android יכול ליצור מחדש Fragments וה-constructor נקרא ללא ארגומנטים.

---

### מתודה: `onCreateView`
- **סוג:** `public`
- **ערך מוחזר:** `View` (ממשק להצגה)
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `inflater` | `LayoutInflater` | יוצר View מ-XML |
| `container` | `ViewGroup` | מיכל הורה |
| `savedInstanceState` | `Bundle` | מצב שמור |

- **מה עושה:**
  1. "מנפח" (inflate) את ה-layout ‏`fragment_drawer_placeholder.xml`.
  2. מאתר `TextView` לפי ID ‏`tvPlaceholder`.
  3. אם הועברו ארגומנטים — מגדיר את הטקסט.
  4. מחזיר את ה-View המוכן.
- **מתי נקרא:** אוטומטית בעת הצגת ה-Fragment.

---

## 4. מחזור חיים

| מתודה | מתי נקראת | מה קורה |
|-------|-----------|---------|
| `onCreateView` | בעת יצירת ה-UI של ה-Fragment | ה-layout מנופח, הטקסט מוגדר |

---

## 5. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `TextView` | `tvPlaceholder` | מציג את הטקסט שהועבר |

---

## 6. אינטראקציה עם רכיבים אחרים

- נוצר ומוכנס למיכל ה-Activity דרך `FragmentManager`.
- מקבל נתונים דרך `Bundle` (ארגומנטים של ה-Fragment).

---

## 7. לוגיקה כללית

1. ה-Activity קוראת ל-`newInstance("טקסט")`.
2. ה-Fragment נוצר עם הטקסט השמור.
3. בעת הצגה, הטקסט מחולץ מהארגומנטים ומוצג.

---

## 8. הסבר פשוט

> זה כמו לוח מודעות ריק: מישהו כותב עליו הודעה (מעביר דרך `newInstance`), והלוח פשוט מציג אותה לכולם שמסתכלים על המסך הזה.

---
---

# 3. `RadioFilterFragment`

## 1. מידע כללי

- **שם המחלקה:** `RadioFilterFragment`
- **סוג:** Fragment
- **מטרה:** מציג רשימת ספרים עם סינון לפי שפה באמצעות כפתורי רדיו (RadioButton). טוען ספרים מ-XML ומקבץ אותם לפי שפה.
- **אינטראקציה:** משתמש ב-`BookRecyclerAdapter` ו-`RecyclerView` להצגה, ב-`RadioGroup` לבחירת שפה.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `booksByLanguage` | `Map<String, List<Book>>` | מילון: שפה → רשימת ספרים | `loadAndGroupBooksFromXml()`, `updateRecyclerView()` |
| `recyclerView` | `RecyclerView` | רשימה להצגת ספרים | `onCreateView()`, `updateRecyclerView()` |
| `adapter` | `BookRecyclerAdapter` | מתאם ל-RecyclerView | `onCreateView()`, `updateRecyclerView()` |

---

## 3. מתודות המחלקה

### מתודה: `onCreate`
- **סוג:** `public`
- **ערך מוחזר:** `void`
- **מה עושה:** קורא ל-`loadAndGroupBooksFromXml()` להכנת נתונים **לפני** יצירת ה-UI.

---

### מתודה: `onCreateView`
- **סוג:** `public`
- **ערך מוחזר:** `View`
- **מה עושה:**
  1. מנפח layout ‏`fragment_radio_filter`.
  2. מאתר `RadioGroup` ו-`RecyclerView`.
  3. מגדיר RecyclerView: `LinearLayoutManager` + מתאם ריק.
  4. מגדיר מאזין על `RadioGroup`.
  5. בעת בחירת כפתור רדיו קובע את השפה וקורא ל-`updateRecyclerView`.

---

### מתודה: `updateRecyclerView`
- **סוג:** `private`
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `language` | `String` | השפה הנבחרת |

- **מה עושה:**
  1. מקבל רשימת ספרים לשפה הנבחרת מ-`booksByLanguage`.
  2. יוצר מתאם חדש עם הרשימה המסוננת.
  3. מגדיר את המתאם החדש ב-RecyclerView.
- **⚠️ שיפור אפשרי:** במקום יצירת מתאם חדש בכל פעם, עדיף לעדכן את הנתונים במתאם הקיים דרך `notifyDataSetChanged()` או `DiffUtil`. זה יעיל יותר מבחינת זיכרון.

---

### מתודה: `loadAndGroupBooksFromXml`
- **סוג:** `private`
- **מה עושה:**
  1. מאתחל `booksByLanguage` כ-HashMap ריק.
  2. מנתח את קובץ XML ‏`R.xml.books`.
  3. עבור כל ספר: יוצר `Book`, מוסיף לקבוצה המתאימה לפי שפה.
  4. `computeIfAbsent` — יוצר רשימה חדשה אם עוד אין לשפה זו.

---

## 4. מחזור חיים

| מתודה | מתי נקראת | מה קורה |
|-------|-----------|---------|
| `onCreate` | לפני יצירת UI | טעינה וקיבוץ ספרים |
| `onCreateView` | בעת יצירת UI | הגדרת RecyclerView ו-RadioGroup |

---

## 5. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `RadioGroup` | `radioGroupLanguages` | בחירת שפה לסינון |
| `RadioButton` | `radioEnglish`, `radioFrench`, `radioGerman` | שפות ספציפיות |
| `RecyclerView` | `rvRadioFilter` | מציג רשימה מסוננת |

---

## 6. לוגיקה כללית

1. בהתחלה — כל הספרים נטענים ומסודרים לפי שפה למילון.
2. המשתמש בוחר שפה ← הרשימה מסוננת ← RecyclerView מתעדכן.

---

## 7. הסבר פשוט

> דמיינו סלים עם ספרים: באחד ספרים באנגלית, בשני בצרפתית, בשלישי בגרמנית. כשלוחצים על כפתור רדיו, התוכנית פשוט לוקחת את הסל הנכון ומציגה את תוכנו.

---
---

# 4. `ListViewSection`

## 1. מידע כללי

- **שם המחלקה:** `ListViewSection`
- **סוג:** Activity
- **מטרה:** המסך הראשי של חלק ListView. מכיל 9 כפתורים, כל אחד פותח Fragment נפרד עם הדגמה של סוג רשימה שונה.
- **אינטראקציה:** מפעיל 9 Fragments שונים דרך `FragmentManager`. מכריח כיוון לרוחב.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `books` | `ArrayList<Book>` | רשימת ספרים מ-XML | מועבר לכל ה-Fragments |
| `bLV1`–`bLV9` | `Button` | 9 כפתורים להפעלת Fragments | `onCreate()` |

---

## 3. מתודות המחלקה

### מתודה: `onCreate`
- **סוג:** `protected`
- **מה עושה:**
  1. מגדיר את ה-layout.
  2. מכריח **כיוון לרוחב** (`SCREEN_ORIENTATION_LANDSCAPE`).
  3. טוען ספרים מ-XML.
  4. עבור כל אחד מ-9 הכפתורים:
     - מאתר לפי ID.
     - מגדיר `OnClickListener`.
     - בלחיצה יוצר Fragment מתאים דרך `newInstance(books)`.
     - ממקם אותו במיכל `flContainer` דרך `FragmentManager`.

---

### מתודה: `loadBooksFromXml`
- **סוג:** `private`
- **מה עושה:** זהה ל-`ListWithPickersActivity` — מנתח XML וממלא `books`.
- **⚠️ כפילות קוד:** מתודת `loadBooksFromXml` מכופלת במספר מחלקות. שיטה טובה תהיה להוציא אותה למחלקת utility נפרדת `XmlBookLoader`.

---

## 4. מחזור חיים

| מתודה | מתי נקראת | מה קורה |
|-------|-----------|---------|
| `onCreate` | בעת יצירת Activity | הגדרת כל הכפתורים, טעינת ספרים |

---

## 5. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `Button` × 9 | `bLV1`–`bLV9` | כל אחד פותח Fragment משלו |
| `FrameLayout` | `flContainer` | מיכל ל-Fragments |

---

## 6. אינטראקציה עם רכיבים אחרים

| כפתור | Fragment שמופעל |
|-------|----------------|
| bLV1 | `SimpleListFragment` |
| bLV2 | `IconListFragment` |
| bLV3 | `ChecklistFragment` |
| bLV4 | `CustomListFragment` |
| bLV5 | `LiveSearchFragment` |
| bLV6 | `ContextMenuFragment` |
| bLV7 | `ListWithButtonsFragment` |
| bLV8 | `ExpandableListFragment` |
| bLV9 | `DragDropListFragment` |

---

## 7. לוגיקה כללית

זהו "תפריט הדגמות": לוחצים כפתור — מימין מופיע סגנון רשימה מתאים.

---

## 8. הסבר פשוט

> זהו שלט רחוק עם 9 כפתורים. כל כפתור מציג דרך שונה להצגת אותה רשימת ספרים — כמו "עיצובים" שונים לאותם נתונים.

---
---

# 5. `ExpandableListFragment`

## 1. מידע כללי

- **שם המחלקה:** `ExpandableListFragment`
- **סוג:** Fragment
- **מטרה:** מציג רשימת ספרים כרשימה מתרחבת (expandable). משתמש ב-`ExpandableBookAdapter`.
- **אינטראקציה:** מקבל רשימת ספרים מ-`ListViewSection`, מעביר ל-`ExpandableBookAdapter`.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `ARG_BOOKS` | `String` (קבוע) | מפתח ל-Bundle | `newInstance()`, `onCreate()` |
| `books` | `ArrayList<Book>` | רשימת ספרים | `onCreateView()` |

---

## 3. מתודות המחלקה

### מתודה: `newInstance`
- **סוג:** `public static`
- **פרמטרים:** `ArrayList<Book> books`
- **מה עושה:** יוצר Fragment ומעביר רשימת ספרים דרך `Bundle` (סריאליזציה — אריזת אובייקטים להעברה).
- **⚠️ חשוב:** `Book` חייב לממש את ממשק `Serializable`, אחרת תהיה שגיאה.

---

### מתודה: `onCreate`
- **סוג:** `public`
- **מה עושה:** מחלץ את `books` מ-`Bundle` דרך `getSerializable(ARG_BOOKS)`.
- **⚠️ הערה:** `getSerializable` מיושן ב-API 33+. מומלץ להשתמש ב-`getSerializable(key, Class)` או ב-`Parcelable` לביצועים טובים יותר.

---

### מתודה: `onCreateView`
- **סוג:** `public`
- **מה עושה:**
  1. מנפח layout ‏`fragment_expandable_list`.
  2. מאתר `ListView` עם ID ‏`lvExpandable`.
  3. אם `books` לא null — יוצר `ExpandableBookAdapter` ומגדיר אותו.
- **מתי נקרא:** בעת הצגת ה-Fragment.

---

## 4. מחזור חיים

| מתודה | מתי נקראת | מה קורה |
|-------|-----------|---------|
| `onCreate` | לפני UI | מחלץ books מ-Bundle |
| `onCreateView` | בעת יצירת UI | מגדיר ListView |

---

## 5. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `ListView` | `lvExpandable` | מציג רשימה מתרחבת |

---

## 6. לוגיקה כללית

1. `ListViewSection` יוצרת Fragment ומעבירה רשימת ספרים.
2. ה-Fragment פורם את הרשימה ומציג אותה כרשימה מתרחבת.

---

## 7. הסבר פשוט

> כמו תיקיות בסייר קבצים: אפשר ללחוץ ולפתוח את תוכנן. ה-Fragment מקבל ספרים ומציג אותם כך שכל אחד יכול "להתרחב" לצפייה בפרטים.

---
---

# 6. `BookGridAdapter`

## 1. מידע כללי

- **שם המחלקה:** `BookGridAdapter`
- **סוג:** Adapter (מתאם ל-RecyclerView)
- **מטרה:** מציג ספרים בפריסת רשת (grid). כל תא מציג מחבר, כותרת, שפה ודגל מדינה. בלחיצה — תיבת דו-שיח עם פרטים.
- **אינטראקציה:** משמש עם `RecyclerView`, עובד עם אובייקטי `Book`.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `context` | `Context` | הקשר האפליקציה | יצירת View, AlertDialog |
| `books` | `ArrayList<Book>` | רשימת ספרים להצגה | `onBindViewHolder`, `getItemCount` |
| `languageIcons` | `Map<String, String>` | מילון: שפה → דגל (emoji) | `onBindViewHolder` |

---

## 3. מתודות המחלקה

### מתודה: `onCreateViewHolder`
- **סוג:** `public`
- **ערך מוחזר:** `BookGridViewHolder`
- **מה עושה:** "מנפח" layout ‏`grid_list_item.xml` ויוצר `ViewHolder` — אובייקט שמחזיק הפניות לכל ה-Views של הפריט.
- **מתי נקרא:** כשה-RecyclerView צריך תא חדש (נוצר רק מספר פעמים, אחר כך מתעשר).

---

### מתודה: `onBindViewHolder`
- **סוג:** `public`
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `holder` | `BookGridViewHolder` | ViewHolder של הפריט הנוכחי |
| `position` | `int` | אינדקס הספר ברשימה |

- **מה עושה:**
  1. מקבל ספר לפי מיקום.
  2. ממלא את כל `TextViews` בנתוני הספר.
  3. מגדיר דגל דרך `languageIcons`.
  4. מגדיר `OnClickListener`: בלחיצה מציג `AlertDialog` עם פרטי הספר.

---

### מתודה: `getItemCount`
- **סוג:** `public`
- **ערך מוחזר:** `int` — מספר הספרים.
- **מתי נקרא:** RecyclerView קורא אוטומטית לקביעת גודל הרשימה.

---

### מחלקה פנימית: `BookGridViewHolder`
- **סוג:** `public static class`
- **מטרה:** מחזיק הפניות ל-Views בתוך פריט רשת אחד (תבנית ViewHolder לאופטימיזציה).
- **שדות:** `tvAuthor`, `tvTitle`, `tvLanguage`, `tvFlag`.

---

## 4. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `TextView` | `tvAuthorGrid` | מחבר הספר |
| `TextView` | `tvTitleGrid` | כותרת הספר |
| `TextView` | `tvLanguageGrid` | שפת הספר |
| `TextView` | `tvFlagGrid` | דגל השפה (emoji) |

---

## 5. לוגיקה כללית

RecyclerView מבקש ViewHolder ← המתאם יוצר או מעשה שוב ← ממלא בנתונים מ-`books[position]` ← המשתמש רואה רשת ספרים.

---

## 6. הסבר פשוט

> מתאם הוא כמו מתרגם בין נתונים (רשימת ספרים) למסך (רשת תאים). כל תא הוא "כרטיסיית" ספר עם דגל מדינה. לחצת — קיבלת פרטים.

---
---

# 7. `RecyclerViewFragment`

## 1. מידע כללי

- **שם המחלקה:** `RecyclerViewFragment`
- **סוג:** Fragment
- **מטרה:** מציג רשימת ספרים ב-RecyclerView עם אפשרות לשנות כיוון (אנכי/אופקי) וסדר (רגיל/הפוך) דרך RadioGroup ו-CheckBox.
- **אינטראקציה:** משתמש ב-`BookRecyclerAdapter`, ‏`LinearLayoutManager`.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `ARG_BOOKS` | `String` (קבוע) | מפתח Bundle | `newInstance`, `onCreate` |
| `books` | `ArrayList<Book>` | רשימת ספרים | מועבר למתאם |
| `recyclerView` | `RecyclerView` | רשימה על המסך | `onCreateView` |
| `layoutManager` | `LinearLayoutManager` | מנהל פריסת פריטים | משתנה לפי RadioButton/CheckBox |

---

## 3. מתודות המחלקה

### מתודה: `newInstance`
- **סוג:** `public static`
- **מה עושה:** יוצר Fragment עם ספרים דרך Bundle.

---

### מתודה: `onCreate`
- **סוג:** `public`
- **מה עושה:** מחלץ רשימת `books` מ-Bundle.

---

### מתודה: `onCreateView`
- **סוג:** `public`
- **מה עושה:**
  1. מנפח layout ‏`fragment_recycler_view`.
  2. מאתר RecyclerView, RadioGroup, CheckBox.
  3. מגדיר `LinearLayoutManager` ו-`BookRecyclerAdapter`.
  4. מאזין RadioGroup: מחליף כיוון (`VERTICAL`/`HORIZONTAL`).
  5. מאזין CheckBox: מחליף/מבטל סדר הפוך (`setReverseLayout`).

---

## 4. מחזור חיים

| מתודה | מתי נקראת | מה קורה |
|-------|-----------|---------|
| `onCreate` | לפני UI | חילוץ נתונים |
| `onCreateView` | בעת יצירת UI | הגדרת RecyclerView ובקרות |

---

## 5. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `RecyclerView` | `rvBooks` | רשימת ספרים |
| `RadioGroup` | `rgOrientation` | בחירת כיוון |
| `RadioButton` | `rbVertical`, `rbHorizontal` | אנכי / אופקי |
| `CheckBox` | `cbReverse` | סדר הפוך |

---

## 6. לוגיקה כללית

המשתמש שולט בתצוגת הרשימה בזמן אמת: משנה כיוון וסדר — RecyclerView מסתדר מחדש מיידית.

---

## 7. הסבר פשוט

> כמו פיד תמונות: אפשר לגלול אנכית או אופקית, ואפשר להפוך — להתחיל מהסוף. הכל ללא טעינה מחדש של נתונים.

---
---

# 8. `CustomBookAdapter`

## 1. מידע כללי

- **שם המחלקה:** `CustomBookAdapter`
- **סוג:** Adapter (יורש מ-`ArrayAdapter<Book>`)
- **מטרה:** מתאם מותאם אישית ל-`ListView`. מציג ספרים עם מחבר, כותרת, שפה ודגל. לחיצה על כותרת — `AlertDialog`.
- **אינטראקציה:** משמש ב-`CustomListFragment` עם `ListView`.

---

## 2. משתנים (שדות המחלקה)

| שם | סוג | מטרה | היכן משמש |
|----|-----|------|-----------|
| `languageIcons` | `Map<String, String>` | שפה → דגל-emoji | `getView()` |

---

## 3. מתודות המחלקה

### מתודה: Constructor ‏`CustomBookAdapter`
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `context` | `Context` | הקשר |
| `books` | `ArrayList<Book>` | רשימת ספרים |

- **מה עושה:**
  1. קורא ל-constructor של `ArrayAdapter` עם `layout = 0` (layout מותאם אישית).
  2. מאתחל מילון דגלים.

---

### מתודה: `getView`
- **סוג:** `public`
- **ערך מוחזר:** `View`
- **פרמטרים:**

| שם | סוג | תיאור |
|----|-----|-------|
| `position` | `int` | מיקום ברשימה |
| `convertView` | `View` | View לשימוש חוזר (יכול להיות null) |
| `parent` | `ViewGroup` | מיכל הורה |

- **מה עושה:**
  1. אם `convertView == null` — מנפח `custom_list_item.xml` (תבנית view recycling).
  2. מקבל ספר לפי מיקום.
  3. ממלא TextViews בנתונים.
  4. מגדיר `OnClickListener` על `tvTitle` עם `AlertDialog`.
- **מה חשוב:** תבנית **view recycling** ‏(`convertView`) — אופטימיזציה: במקום ליצור View חדש בכל פעם, משתמש בישן.
- **⚠️ המלצה:** שיטה עדיפה היא תבנית **ViewHolder** (שמירת הפניות מ-`findViewById`) כדי לא לקרוא ל-`findViewById` בכל פעם.

---

## 4. אינטראקציה עם ממשק המשתמש (UI)

| אלמנט | ID | כיצד משמש |
|-------|-----|----------|
| `TextView` | `tvAuthor` | מחבר הספר |
| `TextView` | `tvTitle` | כותרת (ניתן ללחיצה) |
| `TextView` | `tvLanguage` | שפה |
| `TextView` | `tvFlag` | דגל-emoji |

---

## 5. לוגיקה כללית

ListView מבקש View עבור כל מיקום ← המתאם מעשה שוב או יוצר View ← ממלא בנתוני ספר.

---

## 6. הסבר פשוט

> מתאם הוא כמו טבח במסעדה: לוקח מרכיבים (נתוני ספר) ומכין מנה (שורת רשימה). אם צלחת (View) כבר קיימת — פשוט מניח עליה מרכיבים חדשים, לא לוקח צלחת חדשה.

---

*המסמך הוכן להגנה על פרויקט לימודי בפיתוח Android.*

</div>
