pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Compiling Java application'
                bat 'javac App.java apptests.java'
            }
        }
        stage('Test') {
            steps {
                echo 'Executing automated tests'
                bat 'java -cp . apptests'
            }
        }
        stage('Run Application') {
            steps {
                echo 'Running Java Application'
                bat 'java -cp . App'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
        }
        failure {
            echo 'CI Pipeline Failed'
        }
    }
}
