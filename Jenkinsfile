pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10'
    }

    stages {
        stage('SCM Synchronization') {
            steps {
                checkout scm
            }
        }

        stage('Maven Validate') {
            steps {
                bat 'mvn validate'
            }
        }

        stage('Maven Clean Package') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('JUnit Test Results') {
            steps {
                junit 'target/surefire-reports/*.xml'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }
    }
}