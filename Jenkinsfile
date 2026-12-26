// Jenkinsfile optionnel (pour un job de type "Pipeline").
// Les noms 'JDK21' et 'Maven3' doivent etre identiques a ceux declares dans
// Administrer Jenkins > Outils (Configuration globale des outils).
// Sous Linux, remplacer chaque "bat" par "sh".
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                bat 'mvn -B clean compile'
            }
        }
        stage('Test') {
            steps {
                bat 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                bat 'mvn -B -DskipTests package'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
        }
    }
}
