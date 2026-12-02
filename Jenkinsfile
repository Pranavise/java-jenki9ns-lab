pipeline{
    agent any

    stages{
        stage('Checkout'){
            steps{
                checkout scm
            }
        }
        stage('Build'){
            steps{
                echo 'Compiling Java application'
                bat 'javac App.java AppTest.java'
            }
        }
        stage('Test'){
            steps{
                echo 'Executing automated tests'
                bat 'java -cp . AppTest'
            }
        }
        stage('Run Application'){
            steps{
                echo 'Running Java APllication'
                bat 'java -cp . AppTest'
            }
        }
    }
    post{
        success{
            echo 'CI Pipeline comleted successfully'
        }
        failure{
            echo 'CI Pipeline Failed'
        }
    }
}
