import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.iterator
import kotlin.math.*



fun main() {
//In the map, key is name, list goes (desc, importance, points)
    val list: MutableMap<String, Task> = mutableMapOf()
    var points = 0
    var again = true

    while(again) {
        optionsList(list, points)
        var choice = readLine()

        when (choice) {
            "1" -> points += completeTask(list)
            "2" -> addTask(list)
            "3" -> deleteTask(list)
            "4" -> again = false
            else -> println("Please input one of the option numbers")
        }
    }
    println("Exiting...")
}


fun optionsList(tasks : MutableMap<String, Task>, points : Int){ //Will display the options list
    println("Please input the number of the selected option")
    println("Options: 1) Complete Task | 2) New Task | 3) Delete Task | 4) Quit | You have $points points")
    for ((item,value) in tasks){
        print("| $item: ${value.desc} | Importance: ${value.importance}")
        if(value is manyTimesTask){
            println(" | ${value.timesComplete} / ${value.neededTimes}")

        }
        else{
            println()
        }
    }
}

fun addTask(tasks : MutableMap<String, Task>){
    println("New Task!")
    var again= true

    while (again) {
    println("Is this a 1) One Time task | 2) Multi-step Task | 3) Repeating Task | 4) Go back")
    var choice = readLine()
        when (choice) {
            "1" -> {
                println("What is the task's name?")
                val name = readLine()!!
                println("What do you need to do for the task?")
                val desc = readLine()!!
                println("How important is this task? (1-50, 1 is high importance)")
                var importance = readLine()!!.toInt()
                if (importance < 1){
                    importance = 1
                }
                if (importance > 50){
                    importance = 50
                }
                val newTask = oneTimeTask(name, desc, importance)
                tasks[name] = newTask
                again = false



            }


            "2" -> {
                println("What is the task's name?")
                val name = readLine()!!
                println("What do you need to do for the task?")
                val desc = readLine()!!
                println("How many times do you need to complete this task?")
                val amount = readLine()!!.toInt()
                println("How important is this task? (1-50, 1 is high importance)")
                var importance = readLine()!!.toInt()
                if (importance < 1){
                    importance = 1
                }
                if (importance > 50){
                    importance = 50
                }
                val newTask = manyTimesTask(name, desc, importance, amount)
                tasks[name] = newTask
                again = false
            }
            "3" -> {
                println("What is the task's name?")
                val name = readLine()!!
                println("What do you need to do for the task?")
                val desc = readLine()!!
                println("How important is this task? (1-50, 1 is high importance)")
                var importance = readLine()!!.toInt()
                if (importance < 1){
                    importance = 1
                }
                if (importance > 50){
                    importance = 50
                }
                val newTask = repeatingTask(name, desc, importance)
                tasks[name] = newTask
                again = false

            }
            "4" -> again = false
            else -> println("Please input one of the option's numbers")
        }
    }
}

fun completeTask(tasks : MutableMap<String, Task>) : Int{
    var again = true
    var point : Int = 0
    if (tasks.size > 0) {
        while (again) {
            println("Congrats! Which task did you complete?")
            println("(Please input the number of the task. Input -1 to go back)")
            var number: Int = 1
            var taskList : MutableList<String> = arrayListOf()
            for ((item, value) in tasks) {
                println("$number) $item: ${value.desc}")
                taskList.add(number-1, item )
                ++number
            }


            val choice = readLine()!!.toInt()

            if (choice == -1) {
                again = false
            }
            else if(1 <= choice && choice <= number){
                val title = taskList[choice-1]

                if(tasks[title]!!.complete()){
                    point = tasks[title]!!.getPoints()
                    tasks.remove(title)
                }

                again = false
            }

            else {
                println("Please input a number of the task or -1 to go back")
            }

        }
    }

    else{
        println("There are no tasks to complete!")
        readLine()
        again = false
    }
    return point
}





fun deleteTask(tasks : MutableMap<String, Task>){
    var again = true
    if (tasks.size > 0) {
        while (again) {
            println("Which task would you like to delete?")
            println("(Please input the number of the task. Input -1 to go back)")
            var number: Int = 1
            var taskList : MutableList<String> = arrayListOf()
            for ((item, value) in tasks) {
                println("$number) $item: ${value.desc}")
                taskList.add(number-1, item )
                ++number
            }


            val choice = readLine()!!.toInt()

            if (choice == -1) {
                again = false
            }
            else if(1 <= choice && choice <= number){
                val title = taskList[choice-1]
                println(title)
                tasks.remove(title)

                again = false
            }

            else {
                println("Please input a number of the task or -1 to go back")
            }

        }
    }

    else{
        println("There are no tasks to delete!")
        readLine()
        again = false
    }
}






abstract class Task(val title: String, val desc: String, val importance: Int){

    abstract fun complete(): Boolean
    abstract fun getPoints() : Int
}

class oneTimeTask(title: String, desc: String, importance: Int) : Task(title, desc, importance){
   
    var pointAmount : Int = (ceil((-1.02041 * importance)+101.02041)).toInt()
    

    override fun complete(): Boolean {
        return true
    }

    override fun getPoints(): Int {
        return pointAmount
    }

}

class manyTimesTask(title: String, desc: String, importance: Int, val neededTimes : Int) : Task(title, desc, importance){
    var timesComplete : Int = 0
    var normalPoints : Int = (ceil((-0.918367 * importance)+50.91837)).toInt()
    var finalPoints : Int = (ceil((-0.918367 * importance)+60.91837)).toInt()

    override fun complete(): Boolean {
        timesComplete++
        return timesComplete >= neededTimes
    }
    override fun getPoints(): Int {
        if (timesComplete < neededTimes){
            return normalPoints
        }
        else{
            return finalPoints
        }
    }
}

class repeatingTask(title: String, desc: String, importance: Int) : Task(title, desc, importance){
    var pointAmount = (ceil((-1.12245 * importance) +76.12245)).toInt()
    var timesComplete : Int = 0

    override fun complete(): Boolean {
        timesComplete++
        return false
    }
    override fun getPoints(): Int {
        return pointAmount
    }
}

