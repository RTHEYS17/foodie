import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.Locale.Category

@Parcelize
data class MenuItem(
    val id: String,
    val dishName: String,
    val dishDescription: String,
    val menuItemCategory: String,
    val price: String,
    val description: String
) : Parcelable {
    val category: CharSequence?
        get() {
            TODO()
        }
    val course: CharSequence?
        get() {
            TODO()
        }
}
