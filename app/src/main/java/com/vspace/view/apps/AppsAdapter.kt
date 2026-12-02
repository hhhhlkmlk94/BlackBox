package com.vspace.view.apps

import android.view.View
import android.view.ViewGroup
import cbfg.rvadapter.RVHolder
import cbfg.rvadapter.RVHolderFactory
import com.vspace.R

import com.vspace.bean.AppInfo
import com.vspace.databinding.ItemAppBinding


class AppsAdapter : RVHolderFactory() {
    override fun createViewHolder(parent: ViewGroup?, viewType: Int, item: Any): RVHolder<out Any> {
        return AppsVH(inflate(R.layout.item_app, parent))
    }

    class AppsVH(itemView: View) : RVHolder<AppInfo>(itemView) {
        private val binding = ItemAppBinding.bind(itemView)

        override fun setContent(item: AppInfo, isSelected: Boolean, payload: Any?) {
            binding.icon.setImageDrawable(item.icon)
            binding.name.text = item.name

            // Show XP label for Xposed modules
            binding.cornerLabel.visibility = if (item.isXpModule) View.VISIBLE else View.GONE
            
            // Show SYS label for system apps
            binding.systemLabel.visibility = if (item.isSystemApp && !item.isXpModule) View.VISIBLE else View.GONE
        }
    }
}
