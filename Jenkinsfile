pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven'
    }

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
    }

    parameters {
        choice(
            name: 'SUITE',
            choices: ['testng.xml', 'testng-smoke.xml', 'testng-parallel.xml'],
            description: 'Select the TestNG suite'
        )

        choice(
            name: 'BROWSER',
            choices: ['chrome', 'edge'],
            description: 'Select the browser'
        )

        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode'
        )
    }

    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                checkout scm
            }
        }

        stage('Build') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B clean test-compile'
                    } else {
                        bat 'mvn -B clean test-compile'
                    }
                }
            }
        }

        stage('Test') {
            steps {
                script {
                    def command = "mvn -B test -DsuiteXmlFile=${params.SUITE} -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"

                    if (isUnix()) {
                        sh command
                    } else {
                        bat command
                    }
                }
            }
        }

        stage('Report') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B allure:report'
                    } else {
                        bat 'mvn -B allure:report'
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                try {
                    if (fileExists('target/surefire-reports') ||
                        currentBuild.currentResult == 'SUCCESS') {
                        junit testResults: 'target/surefire-reports/TEST-*.xml'
                    }
                } finally {
                    if (fileExists('target/allure-results')) {
                        allure(
                            commandline: 'Allure-2.29.0',
                            includeProperties: false,
                            jdk: 'JDK21',
                            reportBuildPolicy: 'ALWAYS',
                            results: [[path: 'target/allure-results']]
                        )
                    } else {
                        echo 'No Allure results were generated.'
                    }
                }
            }
        }
    }
}
