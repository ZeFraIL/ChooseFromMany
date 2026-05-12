# תיאור המחלקה: ToggleableFieldsAdapter

## 1. מידע כללי
*   **שם המחלקה:** ToggleableFieldsAdapter
*   **סוג:** אדפטר (RecyclerView.Adapter)
*   **מטרה:** אדפטר זה מאפשר שליטה דינמית בנראות של שדות בודדים בתוך הרשימה. לדוגמה, ניתן להסתיר את כל המחברים או את כל שמות הספרים בלחיצת כפתור אחת.
*   **אינטראקציה:** בשימוש בתוך `ToggleGroupFragment`.

## 2. משתנים (שדות המחלקה)
| שם | סוג | מטרה | היכן בשימוש |
| :--- | :--- | :--- | :--- |
| showTitle, showAuthor, showLanguage | boolean | דגלים הקובעים האם יש להציג את השדות המתאימים | onBindViewHolder, setFieldVisibility |

## 3. מתודות
### onBindViewHolder(ViewHolder holder, int position)
*   **מה המתודה עושה:** 
    1. ממלאת את שדות הטקסט בנתוני הספר.
    2. **ניהול נראות:** משתמשת בערכים של `showTitle`, `showAuthor` ו-`showLanguage`. אם דגל שווה ל-`false`, השדה המתאים מוסתר לחלוטין מהמסך (`View.GONE`).

### setFieldVisibility(boolean showTitle, boolean showAuthor, boolean showLanguage)
*   **סוג:** public
*   **מה המתודה עושה:** מעדכנת את ערכי דגלי הנראות ומאלצת את כל הרשימה להצטייר מחדש.
*   **מתי נקראת:** כאשר המשתמש לוחץ על כפתורי המיתוג בממשק.

## 8. הסבר במילים פשוטות
**ToggleableFieldsAdapter** הוא כמו מתג אור עבור חלקים שונים של הטקסט. דמיינו שלכל שורה ברשימה יש שלוש נורות בלתי נראות: "כותרת", "מחבר" ו"שפה". האדפטר הזה מאפשר לכם ללחוץ על מתג ולכבות באופן מיידי את כל נורות ה"מחבר" בכל הרשימה בבת אחת.
