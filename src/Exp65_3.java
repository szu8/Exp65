class Exp65_3 {
	
    public static void main(String[] args) { 
        // インスタンスを⽣成 
        Student student1 = new Student(); 
        Student student2 = new Student(); 
        Student student3 = new Student(); 
 
 // 1 ⼈⽬のフィールドに値を代⼊ 
        student1.name = "佐藤"; 
        student1.score = 90; 
        student1.attendance = 16; 
 
 // 2 ⼈⽬のフィールドに値を代⼊ 
        student2.name = "⽥中"; 
        student2.attendance = 8; 
 
 // 3 ⼈⽬のフィールドに値を代⼊ 
        student3.name = "鈴⽊"; 
        student3.score = 40; 
        student3.attendance = 30; 
 
 // 1 ⼈⽬のフィールドの値を表⽰ 
        System.out.println("名前：" + student1.name); 
        System.out.println("点数：" + student1.score); 
        System.out.println("出席回数：" + student1.attendance); 
        System.out.println(); 
 
 // 2 ⼈⽬のフィールドの値を表⽰ 
        System.out.println("名前：" + student2.name); 
        System.out.println("点数：" + student2.score); 
        System.out.println("出席回数：" + student2.attendance); 
        System.out.println(); 
 
 // 3 ⼈⽬のフィールドの値を表⽰ 
        System.out.println("名前：" + student3.name); 
        System.out.println("点数：" + student3.score); 
        System.out.println("出席回数：" + student3.attendance); 
    } 
} 