import groovy.json.JsonSlurper

def call(){
    def configText=libraryResource 'InputsConfig.json'
    def config = new JsonSlurper().parseText(configText)
    git branch:config.GIT_BRANCH,
    url:config.REPOSITORY_URL
}