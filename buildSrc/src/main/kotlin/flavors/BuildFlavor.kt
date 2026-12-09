package flavors

import build.BuildDimensions
import com.android.build.api.dsl.ApplicationProductFlavor
import com.android.build.api.dsl.LibraryProductFlavor
import org.gradle.api.NamedDomainObjectContainer

/** Creates matching app and library flavors for the supported distribution variants. */
sealed class BuildFlavor(val name: String) {
    // Used for app
    abstract fun create(nameContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor

    // Used for modules
    abstract fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor

    // Google Flavor
    object Google : BuildFlavor(FlavorTypes.GOOGLE) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.STORE
                applicationIdSuffix = ".$name"
                versionNameSuffix = "-$name"
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.STORE
            }
        }
    }

    object Huawei : BuildFlavor(FlavorTypes.HUAWEI) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.STORE
                applicationIdSuffix = ".$name"
                versionNameSuffix = "-$name"
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.STORE
            }
        }
    }


    object Driver : BuildFlavor(FlavorTypes.DRIVER) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.APP
                applicationIdSuffix = ".$name"
                versionNameSuffix = "-$name"
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.APP
            }
        }
    }


    object Client : BuildFlavor(FlavorTypes.CLIENT) {
        override fun create(nameContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.APP
                applicationIdSuffix = ".$name"
                versionNameSuffix = "-$name"
            }
        }

        override fun createLibrary(nameContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor {
            return nameContainer.create(name) {
                dimension = BuildDimensions.APP
            }
        }
    }
}