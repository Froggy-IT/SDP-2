This project applies Factory and Abstract Factory patterns to a Boba Tea Cafe system.
The Factory Pattern is implemented with the BobaTeaFactory class, which creates teas such as Milk Tea, Fruit Tea, and Matcha Latte using a TeaType enum.
The Abstract Factory Pattern is shown with MenuFactory, which defines seasonal menus. 
SummerMenuFactory produces Fruit Tea and Matcha Latte, while WinterMenuFactory produces Milk Tea and Matcha Latte.
Clean Code principles are applied throughout the project. Class names are meaningful and descriptive. Each class has a single responsibility. 
The code is open for extension and closed for modification, making it easy to add new teas or menus. Enums are used instead of strings to avoid errors. 
The client code is clear and avoids duplication.
Conclusion: The use of Factory and Abstract Factory patterns simplifies object creation and menu management. 
Combined with Clean Code practices, the system is readable, maintainable, and easy to extend.
