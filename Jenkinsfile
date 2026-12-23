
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
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Verify WAR') {
            steps {
                sh 'ls -lh target/Car-API-App.war'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t car-api:latest .'
            }
        }

        stage('Stop Old Container') {
            steps {
                sh '''
                    docker stop car-api-container || true
                    docker rm car-api-container || true
                '''
            }
        }

        stage('Run Container') {
            steps {
                sh '''
                    docker run -d \
                    --name car-api-container \
                    -p 9095:8080 \
                    car-api:latest
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                sh '''
                    sleep 5
                    docker ps -a
                    docker logs --tail 100 car-api-container
                '''
            }
        }
    }
}
