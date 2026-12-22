pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t car-api:latest .'
            }
        }

        stage('Stop Old Container') {
            steps {
                bat '''
                docker stop car-api-container || exit 0
                docker rm car-api-container || exit 0
                '''
            }
        }

        stage('Run Container') {
            steps {
                bat '''
                docker run -d ^
                --name car-api-container ^
                -p 9095:8080 ^
                car-api:latest
                '''
            }
        }
    }
}