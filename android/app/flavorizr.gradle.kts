import com.android.build.gradle.AppExtension

val android = project.extensions.getByType(AppExtension::class.java)

android.apply {
    flavorDimensions("flavor-type")

    productFlavors {
        create("dev") {
            dimension = "flavor-type"
            applicationId = "com.ductv.bamee.dev"
            resValue(type = "string", name = "app_name", value = "[dev] Bamee")
        }
        create("stg") {
            dimension = "flavor-type"
            applicationId = "com.ductv.bamee.stg"
            resValue(type = "string", name = "app_name", value = "[stg] Bamee")
        }
        create("prod") {
            dimension = "flavor-type"
            applicationId = "com.ductv.bamee"
            resValue(type = "string", name = "app_name", value = "Bamee")
        }
    }
}