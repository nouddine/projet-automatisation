pipeline {
    agent any

    tools {
        maven 'Maven-3'
        jdk 'JDK-21'
    }

    stages {
        stage('1. Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('2. Compilation & Verification') {
            steps {
                sh 'mvn clean test-compile'
            }
        }

        stage('3. Tests Fonctionnels (Selenium + Cucumber)') {
            steps {
                sh 'mvn test'
            }
        }
    }

    post {
        always {
            junit '**/target/surefire-reports/*.xml'
        }
        success {
            echo 'Pipeline QA valide avec succes !'
        }
        failure {
            echo 'Echec des tests automatises QA.'
        }
    }
}
