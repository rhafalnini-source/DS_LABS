package Array;

import java.util.Arrays;
import java.util.Scanner;  //استيراد Scanner لقراءة المدخلات من المستخدم

public class Arrayss { // تعريف الكلاس الذي يحتوي على دوال العمليات على المصفوفات
    Scanner scanner = new Scanner(System.in); // إنشاء كائن Scanner لقراءة الأرقام من لوحة المفاتيح

    public void traversal(int[] a) { // تعريف دالة طباعة عناصر المصفوفة من البداية للنهاية
        for (int i = 0; i < a.length; i++)  // حلقة تبدأ من الفهرس 0 وتستمر حتى آخر عنصر (a.length - 1)
            System.out.println("Index[" + i + "]=" + a[i]); // طباعة رقم الفهرس وقيمة العنصر المقابل له
    } // نهاية دالة traversal

    public void reverse_traversal(int[] a) { // تعريف دالة طباعة عناصر المصفوفة بالعكس
        for (int i = a.length - 1; i >= 0; i--)  // حلقة تبدأ من آخر فهرس وتنقص 1 حتى تصل إلى 0
            System.out.println("Index[" + i + "]=" + a[i]);  // طباعة الفهرس وقيمة العنصر في الوضع العكسي
    }// نهاية دالة reverse_traversal

    public void input(int[] a) {  // دالة لإدخال عناصر المصفوفة من المستخدم
        System.out.println("Enter " + a.length + "elements"); // إخبار المستخدم بعدد العناصر المطلوب إدخالها

        for (int i = 0; i < a.length; i++) {  // حلقة للمرور على كل خانة في المصفوفة
            a[i] = scanner.nextInt();  // قراءة عدد صحيح من المستخدم وتخزينه في الموضع i
        }
    }// نهاية دالة input

    public void update(int[] a, int index, int nvalue) { // دالة لتعديل قيمة عنصر عند index محدد
        if (index < 0 || index >= a.length)  // التحقق إذا كان الفهرس خارج حدود المصفوفة
            System.out.println("Index not found"); // طباعة رسالة خطأ عند عدم صحة الفهرس
        else  // إذا كان الفهرس ضمن الحدود الصحيحة
            a[index] = nvalue;  // استبدال القيمة القديمة بالقيمة الجديدة nvalue
    }// نهاية دالة update


    public void delet(int[] a, int index) { // دالة لحذف عنصر عبر وضع 0 مكانه (لا تغيّر حجم المصفوفة)
        if (index < 0 || index >= a.length) // التحقق من أن الفهرس يقع داخل حدود المصفوفة
            System.out.println("Index not found"); // طباعة رسالة في حال كان الفهرس غير موجود
        else  // إذا كان الفهرس صحيحاً
            a[index] = 0;  // تصفير القيمة عند الفهرس المطلوب

    }// نهاية دالة delet

    public void shift_left_delete(int[] a, int index) { // دالة لحذف عنصر وإزاحة ما بعده إلى اليسار
        if (index < 0 || index >= a.length) {  // التحقق من صحة الفهرس قبل بدء الإزاحة
            System.out.println("Index not found"); // طباعة رسالة إذا كان الفهرس خارج الحدود
            return; // الخروج الفوري من الدالة وعدم إكمال التنفيذ
        }
        for (int i = index; i < a.length - 1; i++) { // حلقة تبدأ من index وتقف قبل آخر خانة لتجنب تجاوز الحدود عند i+1
            a[i] = a[i + 1]; // نقل العنصر التالي (يمين) إلى الخانة الحالية (يسار)
        }
        a[a.length - 1] = Integer.MIN_VALUE; // وضع أصغر قيمة ممكنة لـ int في آخر خانة للدلالة على أنها فارغة
    } // نهاية دالة shift_left_delete

    // EX=> a={1,2,3,4,5,6}   s=4 // تعليق يوضح مثالاً على البحث الخطي
    public int linearSearch(int[] a, int svalue) { // دالة البحث الخطي وترجع index القيمة أو -1
        for (int i = 0; i < a.length; i++) { // المرور على عناصر المصفوفة من البداية للنهاية
            if (svalue == a[i]) // مقارنة القيمة المطلوبة بالعنصر الحالي
                return i; // إرجاع الفهرس i فوراً عند العثور على القيمة
        }
        return -1;  // إرجاع -1 إذا انتهت الحلقة ولم يتم العثور على القيمة
    } // نهاية دالة linearSearch

    //arr={4,7,8,9,12,17,19}  s=12  f=0  l=6 // تعليق يوضح مثالاً على مصفوفة مرتبة للبحث الثنائي
    public int binarySearch(int[] a, int svalue, int findex, int lindex) { // دالة البحث الثنائي بحدود بداية ونهاية
        while (findex <= lindex) { // الاستمرار طالما أن حد البداية لم يتجاوز حد النهاية
            int mid = (findex + lindex) / 2; // حساب فهرس المنتصف الحالي
            System.out.println("mid"+mid); // طباعة قيمة mid لتتبع خطوات البحث
            if (svalue == a[mid]) // إذا كانت القيمة المطلوبة هي نفسها عنصر المنتصف
                return mid; // إرجاع موقع المنتصف mid لأننا وجدنا القيمة
            if (svalue > a[mid]) // إذا كانت القيمة المطلوبة أكبر من عنصر المنتصف
                findex = mid + 1; // تضييق البحث إلى النصف الأيمن برفع حد البداية
            if (svalue < a[mid]) // إذا كانت القيمة المطلوبة أصغر من عنصر المنتصف
                lindex = mid - 1; // تضييق البحث إلى النصف الأيسر بإنزال حد النهاية
        }
          return -1; // إرجاع -1 إذا لم يتم العثور على القيمة بعد انتهاء المجال
    } // نهاية دالة binarySearch

} // نهاية كلاس Arrayss
















