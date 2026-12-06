package org.michaelbel.plurals

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.FragmentActivity
import androidx.fragment.compose.AndroidFragment
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

class MainActivity: FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                val backStack = rememberNavBackStack(PluralsViewRoute)

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text(text = stringResource(R.string.app_name)) },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background
                            )
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = backStack.last() == PluralsViewRoute,
                                onClick = { backStack[0] = PluralsViewRoute },
                                label = { Text("View") },
                                icon = {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_xml_24),
                                        contentDescription = null
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                )
                            )

                            NavigationBarItem(
                                selected = backStack.last() == PluralsComposeRoute,
                                onClick = { backStack[0] = PluralsComposeRoute },
                                label = { Text("Compose") },
                                icon = {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_compose_24),
                                        contentDescription = null
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedTextColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                ) { innerPadding ->
                    NavDisplay(
                        backStack = backStack,
                        modifier = Modifier.fillMaxSize().padding(innerPadding),
                        entryProvider = entryProvider {
                            entry<PluralsViewRoute> { AndroidFragment(PluralsFragment::class.java) }
                            entry<PluralsComposeRoute> { PluralsComposable() }
                        }
                    )
                }
            }
        }
    }
}
