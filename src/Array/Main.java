package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){/*System.out.println("texst");*/ // نقطة بداية تشغيل البرنامج (دالة main)
        Arrayss arr= new Arrayss(); // إنشاء كائن arr من كلاس Arrayss لاستدعاء دواله

      int []num={3,7,8,4,9}; // تعريف وتهيئة مصفوفة أعداد صحيحة حجمها 5
      Arrays.sort(num); // ترتيب المصفوفة num تصاعدياً لتصبح {3, 4, 7, 8, 9}
      arr.traversal(num); // استدعاء دالة traversal لطباعة عناصر num بعد الترتيب

      int result =arr.linearSearch(num, 4); // البحث الخطي عن الرقم 4 في المصفوفة num وتخزين الفهرس الناتج[cite: 1]
      System.out.println(result); // طباعة ناتج البحث الخطي (الفهرس أو -1)[cite: 1]

       if(result !=-1) // التحقق مما إذا تم العثور على القيمة أم لا[cite: 1]
           System.out.println("Value found at index:"+result); // طباعة الفهرس الذي وُجدت فيه القيمة[cite: 1]
       else // في حالة عدم العثور على القيمة[cite: 1]
           System.out.println("Value not found"); // طباعة رسالة عدم وجود القيمة[cite: 1]

         result =arr.binarySearch(num,5,0,num.length-1); // البحث الثنائي عن 5 من الفهرس 0 إلى آخر فهرس[cite: 1]
        if(result !=-1) // التحقق إذا كانت النتيجة لا تساوي -1[cite: 1]
            System.out.println("Value found at index:"+result); // طباعة الفهرس الذي وُجدت فيه القيمة[cite: 1]
        else // إذا كانت النتيجة -1 (القيمة 5 غير موجودة)[cite: 1]
            System.out.println("Value not found"); // طباعة رسالة عدم العثور على القيمة[cite: 1]


      int []nums= new int[5]; // تعريف مصفوفة nums بحجم 5 عناصر[cite: 1, 2]

      arr.traversal(num);

       System.out.println("------------");
       arr.reverse_traversal(num); // استدعاء الطباعة العكسية للمصفوفة num[cite: 2]

       System.out.println("------------");
       arr.input(nums); // استدعاء دالة الإدخال لتعبئة مصفوفة nums من المستخدم[cite: 2]
       arr.traversal(nums); // طباعة عناصر nums بعد إدخالها[cite: 2]

       System.out.println("------------");
       arr.update(num, 3, 77); // تعديل العنصر في الفهرس 3 من num ليصبح 77[cite: 2]
       arr.traversal(num); // طباعة num بعد التعديل[cite: 2]

       arr.delet(num, 1); // تصفير العنصر في الفهرس 1 من num[cite: 2]
       arr.traversal(num); // طباعة num بعد دالة delet[cite: 2]


      arr.shift_left_delete(num, 7); // محاولة حذف العنصر عند الفهرس 7 مع إزاحة ما بعده لليسار[cite: 2]
        arr.traversal(num); // طباعة num بعد محاولة الحذف والإزاحة[cite: 2]


    }
} // نهاية كلاس Main

