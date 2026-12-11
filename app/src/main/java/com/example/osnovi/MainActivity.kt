    package com.example.osnovi

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.foundation.layout.padding
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.Book
    import androidx.compose.material.icons.filled.Category
    import androidx.compose.material.icons.filled.Home
    import androidx.compose.material.icons.filled.People
    import androidx.compose.material3.ExperimentalMaterial3Api
    import androidx.compose.material3.Icon
    import androidx.compose.material3.NavigationBar
    import androidx.compose.material3.NavigationBarItem
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Text
    import androidx.compose.material3.TopAppBar
    import androidx.compose.material3.TopAppBarDefaults
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import androidx.navigation.compose.rememberNavController
    import com.example.osnovi.presentation.ui.users.UsersScreen
    import dagger.hilt.android.AndroidEntryPoint
    import dagger.hilt.android.lifecycle.HiltViewModel
    import jakarta.inject.Inject
    import jakarta.inject.Singleton
    import kotlinx.coroutines.Dispatchers
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.asStateFlow
    import kotlinx.coroutines.launch
    import kotlin.collections.emptyList
    import androidx.navigation.compose.NavHost
    import androidx.navigation.compose.composable
    import androidx.navigation.compose.currentBackStackEntryAsState
    import com.example.osnovi.presentation.ui.users.CreateUser
    import com.example.osnovi.presentation.ui.HomeScreen
    import com.example.osnovi.presentation.ui.SplashScreen
    import com.example.osnovi.presentation.ui.books.AddBookScreen
    import com.example.osnovi.presentation.ui.books.BooksScreen
    import com.example.osnovi.presentation.ui.categories.AddCategoryScreen
    import com.example.osnovi.presentation.ui.categories.CategoriesScreen


    data class Student2(
        val name : String,
        val godine : Int
    )

    @Singleton
    class StudentRepository @Inject constructor(

    ){ //vraca listu
        suspend fun getStudent() : List<Student2>{
            return listOf(
                Student2("Marko", 19),
                Student2("Vanja", 20)
            )
        }
    }

    class GetStudentUseCase @Inject constructor(
        private val studentRepository: StudentRepository
    ){
        suspend fun invoke() : List<Student2>{
            return studentRepository.getStudent()
        }
    }

    @HiltViewModel
    class StudentViewModel @Inject constructor(
        private val getStudentUseCase: GetStudentUseCase
    ) : ViewModel() {
        private val _students = MutableStateFlow<List<Student2>>(emptyList())
        val students = _students.asStateFlow()


         fun getStudent() {
             viewModelScope.launch(Dispatchers.IO) {
                 _students.value = getStudentUseCase.invoke()
             }


        }

        override fun onCleared() {
            super.onCleared()
            println("LIFECYCLE: view model onCleared")
        }
    }

    @AndroidEntryPoint
    class MainActivity : ComponentActivity() {


        val list = listOf(1,1,23,5)
        @OptIn(ExperimentalMaterial3Api::class)
        override fun onCreate(savedInstanceState: Bundle?) {
            //val studentViewModel = StudentViewModel(GetStudentUseCase(StudentRepository()))
            super.onCreate(savedInstanceState)
            println("LIFECYCLE: onCreate")

            setContent {
                val navController = rememberNavController()
                val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

                Scaffold(
                     topBar = {
                         if(currentRoute != "splash") TopAppBar(
                            title = {
                                Text("Nasa aplikacija")
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color(0xFF7054B61),
                                titleContentColor = Color.White
                            )
                        )
                    },
                    bottomBar = {
                        if(currentRoute != "splash")  NavigationBar() {
                            NavigationBarItem(
                                selected = currentRoute == "home",
                                onClick = {
                                    navController.navigate("home")
                                },
                                icon = {
                                    Icon(Icons.Default.Home, contentDescription = null)
                                },
                                label = {
                                    Text("Home")
                                }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "users",
                                onClick = {
                                    navController.navigate("users")
                                },
                                icon = {
                                    Icon(Icons.Default.People, contentDescription = null)
                                },
                                label = {
                                    Text("Users")
                                }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "books",
                                onClick = {
                                    navController.navigate("books")
                                },
                                icon = {
                                    Icon(Icons.Default.Book, contentDescription = null)
                                },
                                label = {
                                    Text("Books")
                                }
                            )

                            NavigationBarItem(
                                selected = currentRoute == "categories",
                                onClick = {
                                    navController.navigate("categories")
                                },
                                icon = {
                                    Icon(Icons.Default.Category, contentDescription = null)
                                },
                                label = {
                                    Text("Categories")
                                }
                            )
                        }
                    }
                ){ paddingValues ->

                    NavHost(
                        navController = navController,
                        startDestination = "splash",
                        modifier  = Modifier.padding(paddingValues)
                    ){
                        composable("home"){
                            HomeScreen()
                        }
                        composable("users") {
                            UsersScreen(
                                function = {  navController.navigate("create-user")
                            })
                        }
                        composable("splash") {
                            SplashScreen({
                                navController.navigate("home")
                            })
                        }
                        composable("create-user") {
                            CreateUser({
                                navController.navigate("users")
                            })
                        }
                        composable(
                            "books"
                        ) {
                            BooksScreen(
                                {
                                    navController.navigate("create-book")
                                }
                            )
                        }
                        composable(
                            "create-book"
                        ){
                            AddBookScreen(
                                onBack = {
                                    navController.navigate("books")
                                }
                            )
                        }

                        composable(
                            "categories"
                        ) {
                            CategoriesScreen(onCreateCategory = {
                                navController.navigate("create-category")
                            })
                        }

                        composable("create-category") {
                            AddCategoryScreen( onBack = {
                                navController.navigate("categories")
                            })
                        }
                    }
                }



//                val studentViewModel : StudentViewModel = hiltViewModel()
//                val students = studentViewModel.students.collectAsState()
//
//                Column(
//                    modifier = Modifier.fillMaxSize(),
//                    verticalArrangement = Arrangement.Center,
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {

                    //UsersScreen()
//                    BlockingThread()
////                    Text(
////                        text = stringResource( R.string.naslov),
////                        color = colorResource( R.color.green)
////                    )
//                    Button(
//                        onClick = {
//                             studentViewModel.getStudent()
//                            println("DRUGI_CAS: $students")
//                        }
//                    ) {
//                        Text("Ispisi studente")
//                    }
////
////                    CustomButton()
//
//                    students.value.forEach {
//                        Text("Student: ${it.name}")
//                    }
//
//                    FirstCallback({
//                        println("Korisnik je izabrao $it")
//                    })
//
//                    SecondCallback({
//                        "Poziv callback-a"
//                    })
            //    }

                }
            }

        override fun onStart() {
            super.onStart()
            println("LIFECYCLE: onStart")
        }

        override fun onResume() {
            super.onResume()
            println("LIFECYCLE: onResume")
        }

        override fun onPause() {
            super.onPause()
            println("LIFECYCLE: onPause")
        }

        override fun onStop() {
            super.onStop()
            println("LIFECYCLE: onStop")
        }

        override fun onDestroy() {
            super.onDestroy()
            println("LIFECYCLE: onDestroy")
        }


        }




        fun vezba(){
            //promenjive
            //var i val
            var broj = 1
            broj = 2
            broj = 3

            var drugiBroj = 10

            //tipovi podataka
            //int, double, string, boolean/bool, char
            val treciBroj : Double = 2.0
            val tekst : String = "Tekst"
            val trueVrednost : Boolean = false
            val prviChat : Char = 'A'

            //operatori
            //AND, OR, NOT
            val prviBroj = 1
             drugiBroj = 3
    //        if(prviBroj != 1 || drugiBroj > 5){
    //            println("PRVI_CAS: uslov je ispunjen")
    //        } else {
    //            println("PRVI_CAS: uslov nije ispunjen")
    //        }


            //petlje
            //when
            when(tekst){
                "Tekst" -> {
                    println("PRVI_CAS: uslov je ispunjen")
                }
                "2" -> {
                    println("prvi broj je 2")
                }
                "3" -> {
                    println("prvi broj je 3")
                }
                else -> {
                    println("..")
                }
            }

            //for
            for(i in 1..3){
              println("PRVI_CAS: vrednost u for je $i")
            }

            //while
            var m = 0
            while(m < 4){
                println("PRVI_CAS: m je $m")
                m++
            }

            //repeat
            repeat(4){
                println("PRVI_CAS: repeat")
            }

            //funkcije
            fun prvaFunkcija(broj : Int = 10) : String{
                val noviBroj = broj + 1 //2
                return "123 $noviBroj"
            }
            fun ispisiPozivniBroj(pozivniBroj : String = "+381"){
                //asdfasdf
            }

            val povratnaVrednostt = prvaFunkcija(11)
            ispisiPozivniBroj()
            ispisiPozivniBroj("20")


            //objekti
            class Student(
                val name : String,
                val age : Int
            )

            val studentOne = Student("Marko", 20)
            val studentTwo = Student("Vanja", 19)

            //kolekcije
            //lista
            val firstList = listOf(1, 2, 3, 4)
            firstList.average()
            val secondList = listOf("asd", "123", "iop")
            val thirdList = listOf(
                Student("Mirko", 19),
                Student("Anja", 23)
            )

            thirdList.forEach { student -> //student ->  Student("Mirko", 19)
                println("PRVI_CAS: ime studenta je ${student.name}")
            }

            //set
            val setBrojeva = setOf(1, 2, 3, 3)
            setBrojeva.forEach {
                println("PRVI_CAS: set lista, broj: $it")
            }

            //map
            val mapa = mapOf( //par key-value
                1 to "Marko",
                2 to "Anja"
            )

            mapa.forEach { i, string ->
                println()
            }

            //mutableMap
            val promenjljivaMapa = mutableMapOf(
                1 to "Marko",
                2 to "Anja"
            )

            promenjljivaMapa.remove(1)
            promenjljivaMapa[3] = "Natasa"

            //hashMapa
            val hashMapa = hashMapOf(
                123 to Student("Marko", 20),
                234 to Student("Anja", 19)
            )

            val studentMarko : Student? = hashMapa[99] //null

            //obrada kolekcija
            val novaLista = listOf(1, 2, 3, 4)
            val rezultat = novaLista.find { it  < 0  }

            //filter
            val filtriranaLista = novaLista.filter {
                it < 4

            }.forEach {
                println("PRVI_CAS: filter $it")
            }

    //        filtriranaLista.forEach {
    //            println("PRVI_CAS: filter $it")
    //        }

            //sortiranje
            //sortedBy
            val novaLista3 =listOf(9,4,3,8,6)
            novaLista3.sortedBy { it }.forEach {  }

            val fourthList = listOf(
                Student("Mirko", 23),
                Student("Anja", 19)
            )

            fourthList.sortedBy { it.age }

            //null safety
            var ime : String? = "Natasa"
            ime = null

            ime?.length

            //elvis operator ?:
            val displayName = ime ?: "None"

            //ime!!.length


            //klasa vs interfejs
            val auto = Automobil(2010, "Audi")
            auto.trosenjeGoriva(10)

            //abstract class
            val menadzer = Menadzer(100000)
            val popustMenadzera = menadzer.obracujPopust()
            menadzer.plataSaPremijom

            val operater = Operater(90000)
            val popustOperatera = operater.obracujPopust()
            operater.plataSaPremijom

            //open klasa
            val zivotinja = Pas()
            zivotinja.jede()

            //konstruktori
            //primarni i sekundarni
            val korisnik = Korisnik("Natasa", 28)

            val korisnik2 = Korisnik("Natasa")

            //enkapsulacija
            //public
            //private
            //protected
            //internal
            class BankovniRacun(){
                 var stanje = 20000

                fun podeliStanje() : Int{
                    return stanje -1000
                }
            }

            val bankovniRacun = BankovniRacun()
            bankovniRacun.podeliStanje()

            val danas = Dan.Utorak
            val sutra = Dan.Sreda





        }
        //sealed class
        fun sealedFun(result : Result){
            when(result){
                is Loading -> {
                    println("PRVI_CAS: Stanje se ucitava")
                }
                is Success -> {
                    println("PRVI_CAS: Stanje je uspesno ucitano")
                }
                is Error -> {
                    println("PRVI_CAS: Stanje je neuspesno ucitano")
                }
            }
        }



    sealed class Result
    class Loading : Result()
    class Success : Result()
    class Error : Result()

    enum class Dan{
        Ponedeljak,
        Utorak,
        Sreda,
        Cetvrtak,
        Petak,
        Subota,
        Nedelja
    }
    class Korisnik(ime : String, godine : Int){

        constructor(ime : String) : this(ime, 18){
            println("..")
        }
    }
    open class Zivotinja{
        open fun jede(){
            println("PRVI_CAS: Zivotinja jede")
        }

        fun pije(){
            //asdfad
        }
    }

    class Pas : Zivotinja(){
        override fun jede() {
            super.jede()
            println("PRVI_CAS: Pas jede")
        }

    }


    abstract class Zaposlen(
        val plata : Int
    ){
        val plataSaPremijom = plata + 1000


        abstract fun obracujPopust() : Double

    }

    class Menadzer(
        val plataMenadzera : Int
    ) : Zaposlen(plataMenadzera){

        override fun obracujPopust(): Double {
            return plataMenadzera / 10.0
        }

    }

    class Operater (
        val plataOperatera : Int
    ) : Zaposlen(plataOperatera){
        override fun obracujPopust(): Double {
            return plataOperatera / 10.2
        }

    }

    interface Vozilo{
        fun trosenjeGoriva(broj : Int){}
    }

    class Automobil (
        var godiste : Int,
        val marku : String
    ) : Vozilo {
        fun ispisiDetalje(){

        }

        override fun trosenjeGoriva(broj : Int) {
            println("PRVI_CAS: Automobil trosi 1l po km")
        }
    }

    class Motor(

    ): Vozilo{
        override fun trosenjeGoriva(broj : Int) {
            println("Automobil trosi 2l po km")
        }
    }